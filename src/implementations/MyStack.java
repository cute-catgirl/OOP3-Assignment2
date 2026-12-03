package implementations;

import java.util.EmptyStackException;
import java.util.NoSuchElementException;
import utilities.Iterator;
import utilities.StackADT;

/**
 * An array-backed implementation of the {@link StackADT} interface,
 * for use in CPRG 304 at SAIT.
 * <p>
 * This class delegates all storage to an internal {@link MyArrayList},
 * treating the end of the list as the top of the stack. {@link #push(String)}
 * appends to the end; {@link #pop()} and {@link #peek()} access the last
 * element. A stack follows a <strong>Last-In, First-Out (LIFO)</strong>
 * ordering policy: the last element pushed is the first one returned.
 * </p>
 *
 * <p><strong>Design Note – String-Specific Implementation:</strong><br>
 * This class is intentionally designed to store {@link String} elements only.
 * A fully reusable, type-safe design would use Java generics (e.g.,
 * {@code MyStack<E>}), allowing any object type to be stored in the stack.
 * Generic programming is outside the scope of CPRG 304 and has therefore
 * been omitted. All element fields, parameters, and return types are fixed
 * as {@link String} throughout this class and its implementations.
 * </p>
 */
public class MyStack implements StackADT
{
	/**
	 * array that stores the stack's elements
	 */
	private MyArrayList stackArray;
	
	/**
	 * constructs an empty stack
	 */
	public MyStack() {
		stackArray = new MyArrayList();
	}
	
	/**
	 * pushes the given string to the top of the stack
	 * 
	 * @param toAdd the string to be pushed
	 * @throws NullPointerException if toAdd is null
	 */
	@Override
	public void push(String toAdd) throws NullPointerException {
		stackArray.add(toAdd);
	}
	
	/**
	 * removes and returns the stack's top string
	 * 
	 * @return the string at the stack's top
	 * @throws EmptyStackException if the stack is empty
	 */
	@Override
	public String pop() throws EmptyStackException {
		checkStackNotEmpty();
		
		return stackArray.remove(stackArray.size() - 1);
	}
	
	/** returns the stack's top string without removing it
	 * 
	 * @throws EmptyStackException if the stack is empty
	 */
	@Override
	public String peek() throws EmptyStackException {
		checkStackNotEmpty();
		
		return stackArray.get(stackArray.size() - 1);
	}
	
	/**
	 * removes all elements from the stack
	 */
	@Override
	public void clear() {
		stackArray = new MyArrayList();
	}
	
	/**
	 * check if the stack is empty
	 * @return true if the stack has no elements
	 */
	@Override
	public boolean isEmpty() {
		return stackArray.isEmpty();
	}
	
	/**
	 * copies the elements of the stack into an array ordered bottom to top and returns it
	 * @param holder the array to use if it is large enough, must not be null
	 * @return an array containing the stack's elements
	 * @throws NullPounterException if holder is null
	 */
	@Override
	public String[] toArray(String[] holder) throws NullPointerException {
		return stackArray.toArray(holder);
	}
	
	/**
	 * checks if the stack contains the given string
	 * @param toFind the string to search for
	 * @return true if at least one string in the stack matches toFind
	 */
	@Override
	public boolean contains(String toFind) throws NullPointerException {
		return stackArray.contains(toFind);
	}
	
	/**
	 * returns the position of the given string in the stack
	 * @param toFind the string to search for
	 * @return the position of toFind's first occurrence within the stack starting at the top of the stack with a position of 1, returning -1 if no matches are found
	 */
	@Override
	public int search(String toFind) {
		for (int i = size() - 1; i >= 0; i--) {
			if (toFind.equals(stackArray.get(i))) {
				return size() - i;
			}
		}
		return -1;
	}
	
	/**
	 * returns an iterator for the stack
	 * @return an iterator that traverses the stack's elements from bottom to top
	 */
	@Override
	public Iterator iterator() {
		return stackArray.iterator();
	}
	
	/**
	 * compares this stack to another stack to see if they are equal
	 * @param that the other stack being compared to this one
	 * @return true if both stacks have identical elements in the same order
	 */
	@Override
	public boolean equals(StackADT that) {
		if (size() != that.size()) {
			return false;
		}
		Iterator thisIterator = iterator();
		Iterator thatIterator = that.iterator();
		
		for (int i = 0; i < size(); i++) {
			String thisCurrent = thisIterator.next();
			String thatCurrent = thatIterator.next();
			if (!thisCurrent.equals(thatCurrent)) {
				return false;
			}
		}
		return true;
	}
	
	/**
	 * returns the number of elements in the stack
	 * @return the current depth of the stack
	 */
	@Override
	public int size() {
		return stackArray.size();
	}
	
	/**
	 * checks that the stack is not empty to reduce repetition of code
	 * 
     * @throws EmptyStackException if the stack's array is empty
     */
	private void checkStackNotEmpty() throws EmptyStackException{
		if (stackArray.isEmpty()) {
			throw new EmptyStackException();
		}
	}
}