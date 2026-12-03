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
	public static void main( String[] args ) {
		MyStack parserStack = new MyStack();
		MyQueue errorQueue = new MyQueue();
		if (args.length > 0) {
			String fileName = args[0];
			try {
				String fileContents = Files.readString(Path.of(fileName));
				fileContents = fileContents.replaceAll("[^({\\[<)}\\]>]", "");
				for (int i = 0; i < fileContents.length(); i++) {
					String c = Character.toString(fileContents.charAt(i));
					if (c.matches("[({\\[<]")) {
						parserStack.push(c);
					} else if (c.matches("[)}\\]>]")) {
						System.out.println(parserStack.peek() + " " + getOpeningBracket(c));
						if (getOpeningBracket(c).equals(parserStack.peek())) {
							System.out.println("e");
							parserStack.pop();
						}
					}
				}
				System.out.println(parserStack.size());
			} catch (IOException e) {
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
