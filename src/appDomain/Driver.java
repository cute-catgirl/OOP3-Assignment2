package appDomain;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.EmptyStackException;
import java.util.Scanner;

import exceptions.EmptyQueueException;
import implementations.MyQueue;
import implementations.MyStack;

public class Driver {
	public static void main( String[] args ) {
		MyStack parserStack = new MyStack();
		MyQueue errorQueue = new MyQueue();
		MyQueue extrasQueue = new MyQueue();
		if (args.length > 0) {
			String fileName = args[0];
			File file = new File(fileName);
			try (Scanner sc = new Scanner(file)){
				// Repeat until EOF
				while (sc.hasNextLine()) {
					String line = sc.nextLine();
					for (int i = 0; i < line.length(); i++) {
						String c = Character.toString(line.charAt(i));
						// If opening bracket
						if (c.matches("[({\\[<]")) {
							// Push on stack
							parserStack.push(c);
						// If closing bracket
						} else if (c.matches("\"[)}\\]>]")) {
							if (!parserStack.isEmpty()) {
								// If matches top of stack
								if (parserStack.peek() == getOpeningBracket(c)) {
									// Pop stack
									parserStack.pop();
								} else if (!errorQueue.isEmpty()) {
									// If matches head of errorQueue
									if (c == errorQueue.peek()) {
										// Dequeue and ignore
										errorQueue.dequeue();
									}
								} else {
									// Search stack for matching opening bracket
									if (parserStack.contains(getOpeningBracket(c))) {
										// If stack has match, pop each E from stack into errorQ
										// until match, report as error
										while (parserStack.peek() != getOpeningBracket(c)) {
											parserStack.pop();
										}
									} else {
										// Add E to extrasQueue
										extrasQueue.enqueue(c);
									}
								}
							} else {
								// If Stack is empty, add to errorQueue
								errorQueue.enqueue(c);
							}
						}
					}
				}
				System.out.println(errorQueue.size());
				// If stack is not empty, pop each E into errorQueue
				if (!parserStack.isEmpty()) {
					for (int i = 0; i < parserStack.size(); i++) {
						errorQueue.enqueue(parserStack.pop());
					}
				}
				// Repeat until both queues are empty
				while (!errorQueue.isEmpty() || !extrasQueue.isEmpty()) {
					// If either queue is empty (but not both), report each E in both queues as error
					if (errorQueue.isEmpty() ^ extrasQueue.isEmpty()) {
						System.out.println("Error");
						if (errorQueue.isEmpty()) {
							extrasQueue.dequeue();
						} else {
							errorQueue.dequeue();
						}
					}
					// If both queues are not empty
					if (!errorQueue.isEmpty() && !extrasQueue.isEmpty()) {
						// Peek both queues
						if (errorQueue.peek() != extrasQueue.peek()) {
							// If they don’t match, dequeue from errorQ and report as error
							System.out.println("Error");
							errorQueue.dequeue();
						} else {
							// Dequeue from both
							errorQueue.dequeue();
							extrasQueue.dequeue();
						}
					}
				}
			} catch (FileNotFoundException e) {
				e.printStackTrace();
			} catch (EmptyStackException e) {
				// This should never trigger since we always check that it isn't empty
				// This just prevents Eclipse from complaining
				System.out.println("Something has gone terribly wrong!");
				e.printStackTrace();
			} catch (EmptyQueueException e) {
				// This should never trigger since we always check that it isn't empty
				// This just prevents Eclipse from complaining
				System.out.println("Something has gone terribly wrong!");
				e.printStackTrace();
			}
		}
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
