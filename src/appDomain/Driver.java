package appDomain;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

import implementations.MyQueue;
import implementations.MyStack;

/**
 * Command line parser that checks a text file for correctly matched
 * brackets: (), {}, [] and &lt;&gt;. All other characters are ignored.
 * <p>
 * Usage: {@code java -jar Parser.jar fileName.txt}
 * </p>
 */
public class Driver {
	
	/**
	 * Parses the file named in the first command line argument and prints
	 * every line that is not properly constructed, in the order found.
	 *
	 * @param args the command line arguments; args[0] is the file name
	 */
	public static void main( String[] args ) {
		// setup parser
		MyStack parserStack = new MyStack();
		MyQueue errorQueue = new MyQueue();
		
		if ( args.length != 1 ) {
			System.out.println("Usage: java -jar Parser.jar <filename>");
			return;
		}
		
		String fileName = args[0];
		
		try (BufferedReader reader = new BufferedReader( new FileReader( fileName ))) {
			String line;
			int lineNumber = 0;
			boolean inBlockComment = false;

			while ( ( line = reader.readLine() ) != null ) {
				lineNumber++;
				inBlockComment = BracketParser.parseLine( line, lineNumber,
						inBlockComment, parserStack, errorQueue );
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		BracketParser.reportUnclosedBrackets( parserStack, errorQueue );
		BracketParser.printResults( fileName, errorQueue);
	}
}
