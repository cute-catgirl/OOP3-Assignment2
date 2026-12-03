package implementations;

import java.util.NoSuchElementException;

import exceptions.EmptyQueueException;
import utilities.Iterator;
import utilities.QueueADT;

/**
 * A doubly linked list-backed implementation of the {@link QueueADT} interface,
 * for use in CPRG 304 at SAIT.
 * <p>
 * This class delegates all storage to an internal {@link MyDLL}, treating
 * index {@code 0} as the front of the queue and the last index as the back.
 * {@link #enqueue(String)} appends to the back; {@link #dequeue()} and
 * {@link #peek()} access the front. A queue follows a
 * <strong>First-In, First-Out (FIFO)</strong> ordering policy: the first
 * element enqueued is the first one returned.
 * </p>
 *
 * <p><strong>Design Note – String-Specific Implementation:</strong><br>
 * This class is intentionally designed to store {@link String} elements only.
 * A fully reusable, type-safe design would use Java generics (e.g.,
 * {@code MyQueue<E>}), allowing any object type to be stored in the queue.
 * Generic programming is outside the scope of CPRG 304 and has therefore
 * been omitted. All element fields, parameters, and return types are fixed
 * as {@link String} throughout this class and its implementations.
 * </p>
 */
public class MyQueue implements QueueADT
{
    private MyDLL queueDLL = new MyDLL();
    
    @Override
    public void enqueue(String toAdd) throws NullPointerException {
        queueDLL.add(toAdd);
    }

    @Override
    public String dequeue() throws EmptyQueueException {
        if (queueDLL.size() == 0) {
            throw new EmptyQueueException();
        }
        return queueDLL.remove(0);
    }

    @Override
    public String peek() throws EmptyQueueException {
        if (queueDLL.size() == 0) {
            throw new EmptyQueueException();
        }
        return queueDLL.get(0);
    }

    @Override
    public void dequeueAll() {
        queueDLL.clear();
    }

    @Override
    public boolean isEmpty() {
        return queueDLL.isEmpty();
    }

    @Override
    public boolean contains(String toFind) throws NullPointerException {
        return queueDLL.contains(toFind);
    }

    @Override
    public int search(String toFind) {
        int indexOf = queueDLL.indexOf(toFind);
        // If not found, we return -1; without this check we'd end up incrementing that to 0
        return indexOf == -1 ? -1 : indexOf + 1;
    }

    @Override
    public Iterator iterator() {
        return new MyQueueIterator();
    }

    @Override
    public boolean equals(QueueADT that) {
        // If the queues are different sizes we immediately know they're not equal
        if (size() != that.size()) return false;
        
        // Iterators for both queues
        Iterator thisIt = iterator();
        Iterator thatIt = that.iterator();
        
        // Loop through, if any items aren't equal we return false
        for (int i = 0; i < size(); i++) {
            String thisString = thisIt.next();
            String thatString = thatIt.next();
            if (!thisString.equals(thatString)) {
                return false;
            }
        }
        // We have made it to the end of the queues, and everything is equal!
        return true;
    }

    @Override
    public String[] toArray(String[] holder) throws NullPointerException {
        // If holder is null, throw a NullPointerException
        if (holder == null) {
            throw new NullPointerException();
        }
        // If holder is too small, create a new array with enough size
        if (holder.length < size()) {
            holder = new String[size()];
        }
        // Populate holder with the contents of the queue
        for (int i = 0; i < size(); i++) {
			holder[i] = queueDLL.get(i);
		}
        return holder;
    }

    @Override
    public int size() {
        return queueDLL.size();
    }
    
    private class MyQueueIterator implements Iterator {
        private String[] copy;
        private int position;
        
        public MyQueueIterator() {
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
}