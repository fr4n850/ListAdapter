package myAdapter;

import java.util.NoSuchElementException;

/**
* HIterator represents the java.util Iterator interface 
* 
*
* @author Francesco Barban 
* 
*/
public interface HIterator
{
	
	/**
	* <p> 
	* Returns true if the iteration has more elements. (In other words, returns true if next would return an element rather than throwing an exception.)
	* </p>
	* @return true if the iterator has more elements.
	*/
	boolean hasNext();
	
	/**
	* <p> 
	* Returns the next element in the iteration.
	* </p>
	* @return the next element in the iteration.
	* @throws NoSuchElementException if iteration has no more elements.
	*/
	Object next();
	
	/**
	* <p> 
	* Removes from the underlying collection the last element returned by the iterator (optional operation).
	* This method can be called only once per call to next.
	* The behavior of an iterator is unspecified if the underlying collection is modified while the iteration is in progress in any way other than by calling this method.
	* </p>
	* @throws IllegalStateException if the next method has not yet been called, or the remove method has already been called after the last call to the next method.
	* @throws UnsupportedOperationException - if the remove operation is not supported by this Iterator.
	*/
	void remove();
	
}