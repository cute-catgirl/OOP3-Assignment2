package implementations;

import java.util.Arrays;
import java.util.NoSuchElementException;
import utilities.Iterator;
import utilities.ListADT;

/**
 * A dynamic array-based implementation of the {@link ListADT} interface,
 * for use in CPRG 304 at SAIT.
 * <p>
 * This class stores {@link String} elements in an internally managed array
 * that grows automatically when capacity is reached. The growth amount is
 * determined by a configurable growth rate expressed as a decimal percentage
 * of the current array length (e.g., {@code 0.25} means 25% growth).
 * All index parameters are zero-based unless otherwise noted.
 * </p>
 *
 * <p><strong>Design Note – String-Specific Implementation:</strong><br>
 * This class is intentionally designed to store {@link String} elements only.
 * A fully reusable, type-safe design would use Java generics (e.g.,
 * {@code MyArrayList<E>}), allowing any object type to be stored in the list.
 * Generic programming is outside the scope of CPRG 304 and has therefore
 * been omitted. All element fields, parameters, and return types are fixed
 * as {@link String} throughout this class and its implementations.
 * </p>
 */
public class MyArrayList implements ListADT
{
    /** The array that stores the elements of the list. */
    private String[] elements;

    /** The number of elements currently stored in the list. */
    private int size;

    /** The growth rate as a decimal percentage of the array length. */
    private double growthRate;

    /**
     * Constructs an empty list.
     */
    public MyArrayList()
    {
        // TODO: initialize the fields
    }

    /**
     * Returns the number of elements currently in the list.
     *
     * @return the current size of the list
     */
    @Override
    public int size()
    {
        // TODO
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Removes all elements from the list.
     */
    @Override
    public void clear()
    {
        // TODO
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Inserts an element at the given index, shifting later elements right.
     *
     * @param index the position at which to insert, from 0 to size()
     * @param toAdd the element to insert
     * @return {@code true} if the insertion was successful
     * @throws NullPointerException if {@code toAdd} is {@code null}
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    @Override
    public boolean add(int index, String toAdd)
            throws NullPointerException, IndexOutOfBoundsException
    {
        // TODO
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Appends an element to the end of the list.
     *
     * @param toAdd the element to append
     * @return {@code true} if the element was added
     * @throws NullPointerException if {@code toAdd} is {@code null}
     */
    @Override
    public boolean add(String toAdd) throws NullPointerException
    {
        // TODO
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Appends all elements of another list, in iterator order.
     *
     * @param toAdd the list of elements to append
     * @return {@code true} if this list changed
     * @throws NullPointerException if the list or one of its elements is
     *         {@code null}
     */
    @Override
    public boolean addAll(ListADT toAdd) throws NullPointerException
    {
        // TODO
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Returns the element at the specified index.
     *
     * @param index the position of the element, from 0 to size() - 1
     * @return the element at that position
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    @Override
    public String get(int index) throws IndexOutOfBoundsException
    {
        // TODO
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Removes the element at the specified index, shifting later elements left.
     *
     * @param index the position of the element, from 0 to size() - 1
     * @return the removed element
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    @Override
    public String remove(int index) throws IndexOutOfBoundsException
    {
        // TODO
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Removes the first occurrence of the specified element.
     *
     * @param toRemove the element to remove
     * @return the removed element, or {@code null} if not found
     * @throws NullPointerException if {@code toRemove} is {@code null}
     */
    @Override
    public String remove(String toRemove) throws NullPointerException
    {
        // TODO
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Replaces the element at the specified index.
     *
     * @param index the position to replace, from 0 to size() - 1
     * @param toChange the new element
     * @return the element previously at that position
     * @throws NullPointerException if {@code toChange} is {@code null}
     * @throws IndexOutOfBoundsException if the index is out of range
     */
    @Override
    public String set(int index, String toChange)
            throws NullPointerException, IndexOutOfBoundsException
    {
        // TODO
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Checks whether the list is empty.
     *
     * @return {@code true} if the list has no elements
     */
    @Override
    public boolean isEmpty()
    {
        // TODO
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Checks whether the list contains the specified element.
     *
     * @param toFind the element to search for
     * @return {@code true} if the element is found
     * @throws NullPointerException if {@code toFind} is {@code null}
     */
    @Override
    public boolean contains(String toFind) throws NullPointerException
    {
        // TODO
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Finds the first occurrence of the specified element.
     *
     * @param toFind the element to search for
     * @return the index of the first match, or -1 if not found
     * @throws NullPointerException if {@code toFind} is {@code null}
     */
    @Override
    public int indexOf(String toFind) throws NullPointerException
    {
        // TODO
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Copies the list's elements, in order, into an array.
     *
     * @param toHold the array to use if it is large enough
     * @return an array containing the list's elements
     * @throws NullPointerException if {@code toHold} is {@code null}
     */
    @Override
    public String[] toArray(String[] toHold) throws NullPointerException
    {
        // TODO
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * Returns an iterator over a copy of the list's elements.
     *
     * @return an iterator that traverses the elements in order
     */
    @Override
    public Iterator iterator()
    {
        // TODO
        throw new UnsupportedOperationException("Not implemented yet");
    }

    /**
     * An iterator that traverses a copy of the list's elements.
     */
    private class MyArrayListIterator implements Iterator
    {
        /** The copy of the elements taken when the iterator is created. */
        private String[] copy;

        /** The index of the next element to return. */
        private int position;

        /**
         * Constructs an iterator over a copy of the current elements.
         */
        public MyArrayListIterator()
        {
            // TODO: copy the elements and initialize the position
        }

        /**
         * Checks whether more elements remain.
         *
         * @return {@code true} if there is another element
         */
        @Override
        public boolean hasNext()
        {
            // TODO
            throw new UnsupportedOperationException("Not implemented yet");
        }

        /**
         * Returns the next element and advances the iterator.
         *
         * @return the next element
         * @throws NoSuchElementException if no elements remain
         */
        @Override
        public String next() throws NoSuchElementException
        {
            // TODO
            throw new UnsupportedOperationException("Not implemented yet");
        }
    }
}