package myAdapter;

import java.util.NoSuchElementException;

/**
* ListIteratorAd is the class I used to implement the HListIterator interface <br>
* 
* Please see the {@link HListIterator} interface that this class implements
* @author Francesco Barban 
* 
*/
public class ListIteratorAd implements HIterator, HListIterator
{
	/**
	* The index used to keep track of the iterator. "next" is the position of this index 
	*/
	protected int index = 0;
	/**
	* The list this iterator operates on 
	*/
	protected HList list = null;
	
	/**
	* necessary for remove() method
	*/
	protected boolean valid_removal = false;
	/**
	* necessary for remove() method
	*/
	protected int last_visited;
	
	/**
	* <p> 
	* makes an iterator, uses the provided starting index and backing list 
	* </p>
	* @param start where the iterator starts on the list 
	* @param instance the list this iterator operates on 
	* @throws IndexOutOfBoundsException if the start parameter is invalid 
	*/
	protected ListIteratorAd(int start, HList instance)
	{
		list = instance;
		index = start;
		if (index < 0 || index > list.size())
		{
			throw new IndexOutOfBoundsException();
		}
		
	}
	
	/*
	protected void grow()
	{
		if ( list instanceof SubList )
		{
			SubList temp = (SubList)list;
			temp.grow();
		}
	}
	
	protected void shrink()
	{
		if ( list instanceof SubList )
		{
			SubList temp = (SubList)list;
			temp.shrink();
		}
	}
	*/
	
	
	/**
	* <p> 
	* Inserts the specified element into the list. 
	* The element is inserted immediately before the next element that would be returned by next, if any, and after the next element that would be returned by previous, if any.
	* (If the list contains no elements, the new element becomes the sole element on the list.) <br>
	* The new element is inserted before the implicit cursor: a subsequent call to next would be unaffected, and a subsequent call to previous would return the new element. 
	* (This call increases by one the value that would be returned by a call to nextIndex or previousIndex.)
	* </p>
	* @param o  the element to insert.
	*/
	public void add(Object o)//
	{
		list.add(index, o);
		valid_removal = false;
		index++; //so the added element is before the iterator 
		//no grow, method calls list's own add ( that has grow )
		return;
	}
	
	/**
	* <p> 
	* Returns true if this list iterator has more elements when traversing the list in the forward direction
	* </p>
	* @return true if the list iterator has more elements when traversing the list in the forward direction.
	*/
	public boolean	hasNext()
	{
		try
		{
			list.get(index); //ArrayOutOfBounds if not present
			return true;
		}
		catch (Exception e)
		{
			//out of bounds, no next
			return false;
		}
	}
	
	/**
	* <p> 
	* Returns true if this list iterator has more elements when traversing the list in the reverse direction. 
	* </p>
	* @return true if the list iterator has more elements when traversing the list in the reverse direction.
	*/
	public boolean	hasPrevious()//
	{
		try
		{
			list.get(index-1); // index-1 is "previous" ArrayOutOfBounds if not present
			return true;
		}
		catch (Exception e)
		{
			//out of bounds, no next
			return false;
		}
	}
	
	/**
	* <p> 
	* Returns the next element in the list. This method may be called repeatedly to iterate through the list, or intermixed with calls to previous to go back and forth.
	* (Note that alternating calls to next and previous will return the same element repeatedly.)
	* </p>
	* @return the next element in the list.
	* @throws NoSuchElementException if the iteration has no next element.
	*/
	public Object next()
	{
		if (!this.hasNext())
		{
			throw new NoSuchElementException();
		}
		Object a = list.get(index);
		last_visited=index;
		valid_removal = true;
		index++;
		return a;
	}
	
	/**
	* <p> 
	* Returns the index of the element that would be returned by a subsequent call to next. (Returns list size if the list iterator is at the end of the list.)
	* </p>
	* @return the index of the element that would be returned by a subsequent call to next, or list size if list iterator is at end of list.
	*/
	public int	nextIndex()//
	{
		return index;
	}
	
	/**
	* <p> 
	* Returns the previous element in the list. This method may be called repeatedly to iterate through the list backwards, or intermixed with calls to next to go back and forth.
	* (Note that alternating calls to next and previous will return the same element repeatedly.)
	* </p>
	* @return the previous element in the list.
	* @throws NoSuchElementException if the iteration has no previous element.
	*/
	public Object	previous()//
	{
		if (!this.hasPrevious())
		{
			throw new NoSuchElementException();
		}
		Object a = list.get(index-1);
		last_visited=index-1;
		valid_removal = true;
		index--;
		return a;
	}
	
	/**
	* <p> 
	* Returns the index of the element that would be returned by a subsequent call to previous. (Returns -1 if the list iterator is at the beginning of the list.)
	* </p>
	* @return the index of the element that would be returned by a subsequent call to previous, or -1 if list iterator is at beginning of list.
	*/
	public int	previousIndex()//
	{
		return index-1;
	}
	
	/**
	* <p> 
	* Removes from the list the last element that was returned by next or previous.
	* This call can only be made once per call to next or previous.
	* It can be made only if ListIterator.add has not been called after the last call to next or previous.
	* </p>
	* @throws HIllegalStateException - neither next nor previous have been called, or remove or add have been called after the last call to next or previous.
	*/
	public void remove()
	{
		if (valid_removal)
		{
			list.remove(last_visited);
			valid_removal = false;
			//delete shifts following elements
			if (last_visited == index-1) //only if delete after next() 
			{
				index--;
			}
		}
		else
		{
			throw new HIllegalStateException("illegal state"); // IllegalStateException is not in CLDC 1.1
		}
		//shrink not necessary, method calls list's own remove ( that has shrink )
		return;
	}
	
	/**
	* <p> 
	* Replaces the last element returned by next or previous with the specified element. 
	* This call can be made only if neither ListIterator.remove nor ListIterator.add have been called after the last call to next or previous.
	* </p>
	* @param o  the element with which to replace the last element returned by next or previous.
	* @throws HIllegalStateException - if neither next nor previous have been called, or remove or add have been called after the last call to next or previous.
	*/
	public void set(Object o)//
	{
		if (valid_removal)
		{
			
			list.set(last_visited, o); //test 
			//valid_removal = false;
		}
		else
		{
			throw new HIllegalStateException();
		}
		return;
	}
	
	/**
	* <p> 
	* {@link java.lang.IllegalStateException} isn't in CLDC 1.1  so I implemented a substitute 
	* </p>
	*/
	protected class HIllegalStateException extends RuntimeException
	{
		/**
		* <p>constructor with message. uses super(m)</p>
		* @param m message shown when thrown 
		*/
		public HIllegalStateException(String m)
		{
			super(m);
		}
		/**
		* <p>constructor with no arguments. uses super()</p>
		*/
		public HIllegalStateException()
		{
			super();
		}
	}
	
	
}

