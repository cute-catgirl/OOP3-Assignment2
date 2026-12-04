package appDomain;

import exceptions.EmptyQueueException;
import implementations.MyQueue;
import implementations.MyStack;
import utilities.Iterator;


/**
 * Helper methods for checking brackets: (), {}, [] and &lt;&gt;.
 * Keeps the bracket rules separate from the command line code in
 * {@link Driver}.
 */
public class BracketParser {

	public static final String OPENING_BRACKETS = "({[<";
	public static final String CLOSING_BRACKETS = ")}]>";
	
	/**
	 * Checks one line of the file and updates the stack and error queue.
	 * Text inside comments (// and block comments) and inside string or
	 * character literals is ignored.
	 *
	 * @param line the text of the line
	 * @param lineNumber the number of the line
	 * @param inBlockComment {@code true} if the line starts inside a block comment
	 * @param openBrackets the stack of brackets still open
	 * @param errors the queue of error messages
	 * @return {@code true} if the line ends inside a block comment
	 */
	public static boolean parseLine( String line, int lineNumber, boolean inBlockComment,
			MyStack openBrackets, MyQueue errors ) {
		int i = 0;

		while ( i < line.length() ) {
			char c = line.charAt( i );
			
			if ( inBlockComment ) {
				if ( c == '*' && i + 1 < line.length() && line.charAt( i + 1 ) == '/' ) {
					inBlockComment = false;
					i += 2;
				} else {
					i++;
				}
				continue;
			}
			if ( c == '/' && i + 1 < line.length() ) {
				char next = line.charAt( i + 1 );

				if ( next == '/' ) {
					// The rest of the line is a comment
					break;
				}
				if ( next == '*' ) {
					inBlockComment = true;
					i += 2;
					continue;
				}
			}
			if ( c == '"' ) {
				i = skipStringLiteral( line, i );
				continue;
			}
			if ( c == '\'' ) {
				i = skipCharLiteral( line, i );
				continue;
			}
			if ( OPENING_BRACKETS.indexOf( c ) != -1 && ( c != '<' || isAngleBracket( line, i ) ) ) {
				openBrackets.push( String.valueOf( c ) + lineNumber );
			} else if ( CLOSING_BRACKETS.indexOf( c ) != -1 && ( c != '>' || isAngleBracket( line, i ) ) ) {
				handleClosingBracket( c, lineNumber, openBrackets, errors );
			}
			i++;
		}
		return inBlockComment;
	}
	
	/**
	 * Checks a closing bracket against the stack of open brackets and
	 * records any error in the error queue.
	 *
	 * @param closer the closing bracket that was read
	 * @param lineNumber the line the bracket was on
	 * @param openBrackets the stack of brackets still open
	 * @param errors the queue of error messages
	 */
	public static void handleClosingBracket( char closer, int lineNumber, 
			MyStack openBrackets, MyQueue errors ) {
		char opener = OPENING_BRACKETS.charAt(CLOSING_BRACKETS.indexOf( closer ));
		
		if ( openBrackets.isEmpty()) {
			errors.enqueue( errorMessage( lineNumber, closer ));
		} else if ( openBrackets.peek().charAt(0) == opener ) {
			openBrackets.pop();
		} else if ( stackContains( openBrackets, opener )) {
			while ( openBrackets.peek().charAt(0) != opener ) {
				String entry = openBrackets.pop();
				errors.enqueue( errorMessage( lineOf( entry ), entry.charAt(0)));
			}
			openBrackets.pop();
		} else {
			errors.enqueue( errorMessage(lineNumber, closer));
		}
	}
	

	/**
	 * Adds every bracket still open at the end of the file to the error
	 * queue, from the earliest line to the latest.
	 *
	 * @param openBrackets the stack of brackets still open
	 * @param errors the queue of error messages
	 */
	public static void reportUnclosedBrackets( MyStack openBrackets, MyQueue errors ) {
		// Reverse the stack so the earliest brackets come out first
		MyStack reversed = new MyStack();

		while ( !openBrackets.isEmpty()) {
			reversed.push( openBrackets.pop());
		}

		while ( !reversed.isEmpty()) {
			String entry = reversed.pop();
			errors.enqueue( errorMessage( lineOf( entry ), entry.charAt(0)));
		}
	}

	/**
	 * Prints the parsing results to the console.
	 *
	 * @param fileName the name of the file that was parsed
	 * @param errors the queue of error messages
	 */
	public static void printResults( String fileName, MyQueue errors ) {
		if ( errors.isEmpty()) {
			System.out.println( "File: " + fileName + " has no errors." );
			return;
		}

		System.out.println( "Errors in file " + fileName + ":" );

		try {
			while ( !errors.isEmpty() ) {
				System.out.println( errors.dequeue());
			}
		}
		catch ( EmptyQueueException e ) {
			// Cannot happen: the queue was checked before each dequeue
			System.out.println( "Unexpected error while printing results." );
		}
	}

	/**
	 * Checks whether an opening bracket is anywhere in the stack.
	 *
	 * @param openBrackets the stack to search
	 * @param opener the opening bracket to look for
	 * @return {@code true} if the bracket is in the stack
	 */
	private static boolean stackContains( MyStack openBrackets, char opener ) {
		Iterator it = openBrackets.iterator();

		while ( it.hasNext() ) {
			if ( it.next().charAt(0) == opener ) {
				return true;
			}
		}

		return false;
	}

	/**
	 * Gets the line number from a stack entry such as "(12".
	 *
	 * @param entry the stack entry
	 * @return the line number stored in the entry
	 */
	private static int lineOf( String entry ) {
		return Integer.parseInt( entry.substring( 1 ) );
	}

	/**
	 * Builds an error message for one bracket.
	 *
	 * @param lineNumber the line the error is on
	 * @param bracket the bracket that caused the error
	 * @return the message to report
	 */
	private static String errorMessage( int lineNumber, char bracket ) {
		return "Line " + lineNumber + ": Syntax error on \"" + bracket + "\".";
	}
	
	/**
	 * Finds the end of a string literal that starts at the given index.
	 *
	 * @param line the text of the line
	 * @param start the index of the opening quote
	 * @return the index just after the closing quote, or the end of the line
	 */
	private static int skipStringLiteral( String line, int start ) {
		int i = start + 1;

		while ( i < line.length() ) {
			char c = line.charAt( i );

			if ( c == '\\' ) {
				i += 2;
			} else if ( c == '"' ) {
				return i + 1;
			} else {
				i++;
			}
		}
		return line.length();
	}

	/**
	 * Finds the end of a character literal such as '(' or '\n' that starts
	 * at the given index. If the text does not look like one, only the
	 * quote itself is skipped.
	 *
	 * @param line the text of the line
	 * @param start the index of the opening quote
	 * @return the index just after the literal
	 */
	private static int skipCharLiteral( String line, int start ) {
		if ( start + 2 < line.length() && line.charAt( start + 1 ) != '\\'
				&& line.charAt( start + 2 ) == '\'' ) {
			return start + 3;
		}

		if ( start + 3 < line.length() && line.charAt( start + 1 ) == '\\'
				&& line.charAt( start + 3 ) == '\'' ) {
			return start + 4;
		}
		return start + 1;
	}

	/**
	 * Decides whether a '&lt;' or '&gt;' is an angle bracket rather than a
	 * comparison or other operator. Operators such as &lt;=, &gt;=, &lt;&lt;,
	 * &gt;&gt; and -&gt; are never brackets, and a '&lt;' or '&gt;' only counts
	 * if a partner is on the same line.
	 *
	 * @param line the text of the line
	 * @param index the index of the '&lt;' or '&gt;'
	 * @return {@code true} if the character should be treated as a bracket
	 */
	private static boolean isAngleBracket( String line, int index ) {
		char c = line.charAt( index );

		if ( !isAngleCandidate( line, index, c ) ) {
			return false;
		}
		if ( c == '<' ) {
			int end = line.indexOf( "//" );
			end = ( end == -1 ) ? line.length() : end;

			for ( int j = index + 1; j < end; j++ ) {
				if ( isAngleCandidate( line, j, '>' ) ) {
					return true;
				}
			}
		} else {
			for ( int j = index - 1; j >= 0; j-- ) {
				if ( isAngleCandidate( line, j, '<' ) ) {
					return true;
				}
			}
		}
		return false;
	}

	/**
	 * Checks that a '&lt;' or '&gt;' is not part of a longer operator.
	 *
	 * @param line the text of the line
	 * @param index the index of the character
	 * @param expected the character expected at that index
	 * @return {@code true} if the character could be an angle bracket
	 */
	private static boolean isAngleCandidate( String line, int index, char expected ) {
		if ( line.charAt( index ) != expected ) {
			return false;
		}

		char prev = ( index > 0 ) ? line.charAt( index - 1 ) : ' ';
		char next = ( index + 1 < line.length() ) ? line.charAt( index + 1 ) : ' ';

		if ( expected == '<' ) {
			return next != '=' && next != '<' && prev != '<';
		}
		return prev != '-' && prev != '>' && next != '=' && next != '>';
	}
}