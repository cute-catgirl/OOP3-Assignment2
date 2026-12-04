package appDomain;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EmptyStackException;
import java.util.Scanner;

import exceptions.EmptyQueueException;
import implementations.MyQueue;
import implementations.MyStack;

public class Driver {
	final static String OPENING_BRACKETS = "({[<";
	final static String CLOSING_BRACKETS = ")}]>";
	
	public static void main( String[] args ) {
		// setup parser
		MyStack parserStack = new MyStack();
		MyQueue errorQueue = new MyQueue();
		MyQueue extraQueue = new MyQueue();
		
		// TODO: use args to get file name
//		String fileName = "res/test.txt";
		String fileName = "res/testC3.txt";
		try {
			String fileContents = Files.readString(Path.of(fileName));
//			System.out.print(fileContents);

			// Repeat until EOF
			for (int i = 0; i < fileContents.length(); i++) {
				String c = Character.toString(fileContents.charAt(i));
//				System.out.print(c);
					
				// If Opening_Bracket
				if (isOpeningBracket(c)) {
					// Push on stack
//					System.out.print("| push on stack |"); 
					parserStack.push(c);
				} 
				// If Closing_Bracket
				else if (isClosingBracket(c)) {
					String matchingOpenBracket = getOpeningBracket(c);
					// If matches top of stack, pop stack and all is well
					if (matchingOpenBracket.equals(parserStack.peek())) {
//						System.out.print("| If matches top of stack, pop stack and all is well |"); 
						parserStack.pop();
					}
					// Else if matches head of errorQ, dequeue and ignore
					else if (!errorQueue.isEmpty() && matchingOpenBracket.equals(errorQueue.peek())) {
						errorQueue.dequeue();
					}
					// Else if stack is empty, add to errorQ
					else if (parserStack.isEmpty()) {
						errorQueue.enqueue(c);
					}
					// Else
					else {
						// Search stack for matching Opening_Bracket
						int searchDepth = parserStack.search(c);
						// If stack has match
						if (searchDepth != -1) {
							// Pop each E from stack into errorQ until match, report as error
//							for (int j = 0; j < searchDepth; j++) {
								errorQueue.enqueue(parserStack.pop());
//								System.out.print("| bracket error |");
//								System.out.println("Error: bracket error");
//							}
						}
						// Else
						else {
							// Add E to extrasQ
							extraQueue.enqueue(c);
						}
					}
				}
			}
			// Repeat until both queues are empty
			while (!errorQueue.isEmpty() || !extraQueue.isEmpty()) {
				// If either queue is empty (but not both), report each E in both queues as error
				if (errorQueue.isEmpty() && !extraQueue.isEmpty()) {
					// errorQueue empty, extraQueue not empty
					System.out.println("Error: stuff still in extraQueue");
					extraQueue.dequeue();
				} else if (extraQueue.isEmpty() && !errorQueue.isEmpty()) {
					// extraQueue empty, errorQueue not empty
					System.out.println("Error: stuff still in errorQueue");
					errorQueue.dequeue();
				}
				// If both queues are not empty, peek both queues
				else if (!errorQueue.isEmpty() && !extraQueue.isEmpty()) {
					String errorPeek = errorQueue.peek();
					String extraPeek = extraQueue.peek();
					// If they don’t match, dequeue from errorQ and report as error
					if (!errorPeek.equals(extraPeek)) {
						System.out.println("Error: errorQueue peek and extraQueue peek don't match");
					}
					// Else dequeue from both
					else {
						errorQueue.dequeue();
						extraQueue.dequeue();
					}
				}
			}
		} catch (EmptyQueueException e) {
			System.out.println("Error: empty queue error");
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
//		if (args.length > 0) {
//			String fileName = args[0];
//			try {
//				String fileContents = Files.readString(Path.of(fileName));
//				fileContents = fileContents.replaceAll("[^({\\[<)}\\]>]", "");
//				for (int i = 0; i < fileContents.length(); i++) {
//					String c = Character.toString(fileContents.charAt(i));
//					if (c.matches("[({\\[<]")) {
//						parserStack.push(c);
//					} else if (c.matches("[)}\\]>]")) {
//						System.out.println(parserStack.peek() + " " + getOpeningBracket(c));
//						if (getOpeningBracket(c).equals(parserStack.peek())) {
//							System.out.println("e");
//							parserStack.pop();
//						}
//					}
//				}
//				System.out.println(parserStack.size());
//			} catch (IOException e) {
//				e.printStackTrace();
//			}
	}
	private static boolean isOpeningBracket(String c) {
		return OPENING_BRACKETS.indexOf(c) != -1;
	}
	
	private static boolean isClosingBracket(String c) {
		return CLOSING_BRACKETS.indexOf(c) != -1;
	}
	
	private static String getOpeningBracket(String closingBracket) {
		switch (closingBracket) {
			case "]":
				return "[";
			case ")":
				return "(";
			case "}":
				return "{";
			case ">":
				return "<";
			default:
				break;
		}
		return "";
	}
}
