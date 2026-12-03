package implementations;

import java.util.NoSuchElementException;

import utilities.Iterator;
import utilities.ListADT;

/**
 * A doubly linked list (DLL) implementation of the {@link ListADT} interface,
 * for use in CPRG 304 at SAIT.
 * <p>
 * This class stores {@link String} elements in a chain of {@link MyDLLNode}
 * objects, each of which holds a reference to both its predecessor ({@code pred})
 * and its successor ({@code succ}). The list maintains explicit {@code head}
 * and {@code tail} references for O(1) access to both ends of the chain.
 * Insertions and removals at arbitrary positions require O(n) traversal.
 * All index parameters are zero-based unless otherwise noted.
 * </p>
 *
 * <p><strong>Design Note – String-Specific Implementation:</strong><br>
 * This class is intentionally designed to store {@link String} elements only.
 * A fully reusable, type-safe design would use Java generics (e.g.,
 * {@code MyDLL<E>}), allowing any object type to be stored in the list.
 * Generic programming is outside the scope of CPRG 304 and has therefore
 * been omitted. All element fields, parameters, and return types are fixed
 * as {@link String} throughout this class and its implementations.
 * </p>
 */
public class MyDLL implements ListADT
{
	
	private MyDLLNode head;
	private MyDLLNode tail;
	
	private int size;
	
	public MyDLL() {
		this.head = null;
		this.tail = null;
		this.size = 0;
	}

	@Override
	public int size() {
		return this.size;
	}

	@Override
	public void clear() {
		int initialSize = size();
		for (int i = 0; i < initialSize; i++) {
			remove(0);
		}
		
	}

	@Override
	public boolean add(int index, String toAdd) throws NullPointerException, IndexOutOfBoundsException {
		
		if (index < 0 || index > size()) {
			throw new IndexOutOfBoundsException("Supplied index cannot be outside of the DLL");
		}
		checkNotNull(toAdd);
		
		if (index == 0) {
			MyDLLNode newNode = new MyDLLNode(toAdd, null, this.head);

	        if (this.head != null)
	        {
	        	this.head.setPred(newNode);
	        }
	        else
	        {
	        	this.tail = newNode;
	        }

	        this.head = newNode;
	        this.size++;
    	}
    	else if (index == size()) {
    		add(toAdd);
    	}
    	else {
    		MyDLLNode counter = this.head;
    		for (int i = 0; i < index; i++) {
    			counter = counter.getSucc();
    		}
    		// stops at the index we want to insert something, so the new node will go before it
    		MyDLLNode newPrev = counter.getPred();
    		MyDLLNode newNode = new MyDLLNode(toAdd, newPrev, counter);
    		newPrev.setSucc(newNode);
    		counter.setPred(newNode);
    		this.size++;
    	}
		return true;
	}

	@Override
	public boolean add(String toAdd) throws NullPointerException {
		
		checkNotNull(toAdd);
		
		MyDLLNode newNode = new MyDLLNode(toAdd, this.tail, null);

        if (this.tail != null)
        {
        	this.tail.setSucc(newNode);
        }
        else
        {
        	this.head = newNode;
        }

        this.tail = newNode;
        this.size++;
		return true;
	}

	@Override
	public boolean addAll(ListADT toAdd) throws NullPointerException {
		for (int i = 0; i < toAdd.size(); i++) {
			add(toAdd.get(i));
		}
		return true;
	}

	@Override
	public String get(int index) throws IndexOutOfBoundsException {
		
		if (index < 0 || index >= size()) {
			throw new IndexOutOfBoundsException("Supplied index cannot be outside of the DLL");
		}
		
		MyDLLNode counter = this.head;
		for (int i = 0; i < index; i++) {
			counter = counter.getSucc();
		}
		return counter.getElement();
	}

	@Override
	public String remove(int index) throws IndexOutOfBoundsException {
		
		if (index < 0 || index >= size()) {
			throw new IndexOutOfBoundsException("Supplied index cannot be outside of the DLL");
		}
		
		if (index < 0 || index >= size()) {
			throw new IndexOutOfBoundsException("Supplied index cannot be outside of the DLL");
		}
		
		if (index == 0) {
			if (this.head == null)
	        {
	            return null;
	        }

	        String item = this.head.getElement();
	        this.head = this.head.getSucc();

	        if (this.head != null)
	        {
	        	this.head.setPred(null);
	        }
	        else
	        {
	        	this.tail = null;
	        }

	        this.size--;
	        return item;
    	}
    	if (index == size() - 1) {
    		if (this.tail == null) {
        		return null;
        	}
        	
        	String item = this.tail.getElement();
            this.tail = this.tail.getPred();

            if (this.tail != null)
            {
            	this.tail.setSucc(null);
            }
            else
            {
            	this.head = null;
            }

            this.size--;
            return item;
    	}
    	// easier to have separate parts for first and last
    	
    	MyDLLNode counter = this.head;
		for (int i = 0; i < index; i++) {
			counter = counter.getSucc();
		}
		// stops at the index we want to remove
		
		String item = counter.getElement();
		
		MyDLLNode counterPrev = counter.getPred();
		MyDLLNode counterNext = counter.getSucc();
		
		counterPrev.setSucc(counterNext);
		counterNext.setPred(counterPrev);
		
		this.size--;
		
		return item;
	}

	@Override
	public String remove(String toRemove) throws NullPointerException {
		
		checkNotNull(toRemove);
		
		MyDLLNode counter = this.head;
		for (int i = 0; i < size(); i++) {
			if (counter.getElement() == toRemove) {
				remove(i);
				return toRemove;
			}
			counter = counter.getSucc();
		}
		return null;
	}

	@Override
	public String set(int index, String toChange) throws NullPointerException, IndexOutOfBoundsException {
		
		if (index < 0 || index >= size()) {
			throw new IndexOutOfBoundsException("Supplied index cannot be outside of the DLL");
		}
		checkNotNull(toChange);
		
		MyDLLNode counter = this.head;
		for (int i = 0; i < index; i++) {
			counter = counter.getSucc();
		}
		String oldItem = counter.getElement();
		counter.setElement(toChange);
		return oldItem;
	}

	@Override
	public boolean isEmpty() {
		if (size() == 0) {
			return true;
		}
		return false;
	}

	@Override
	public boolean contains(String toFind) throws NullPointerException {
		
		checkNotNull(toFind);
		
		MyDLLNode counter = this.head;
		for (int i = 0; i < size(); i++) {
			if (counter.getElement() == toFind) {
				return true;
			}
			counter = counter.getSucc();
		}
		return false;
	}

	@Override
	public int indexOf(String toFind) throws NullPointerException {
		
		checkNotNull(toFind);
		
		MyDLLNode counter = this.head;
		for (int i = 0; i < size(); i++) {
			if (counter.getElement() == toFind) {
				return i;
			}
			counter = counter.getSucc();
		}
		return -1;
	}

	@Override
	public String[] toArray(String[] toHold) throws NullPointerException {
		String[] newArray;
		
		if (size() <= toHold.length) {
			newArray = toHold;
		}
		else {
			newArray = new String[size()];
		}
		for (int i = 0; i < size(); i++) {
			newArray[i] = get(i);
		}
		return newArray;
	}

	@Override
	public Iterator iterator() {
		return new MyDLLIterator();
	}
	
	private class MyDLLIterator implements Iterator {
		
		private String[] copy;
		
		private int position;

		public MyDLLIterator() {
			copy = toArray(new String[size()]);
			position = 0;
		}
		
		@Override
		public boolean hasNext() {
			return position < copy.length;
		}

		@Override
		public String next() throws NoSuchElementException {
			if (!hasNext())
            {
                throw new NoSuchElementException("No elements remain");
            }

            return copy[position++];
		}
		
	}
	
    private void checkNotNull(Object value)
    {
        if (value == null)
        {
            throw new NullPointerException("Argument cannot be null");
        }
    }
    
}