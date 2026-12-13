package myAdapter;

import java.util.Vector;

/**
* ListAdapter is the class I used to adapt the List interface (J2SE 1.4.2 environment) in Java Micro Edition CLDC 1.1, using a Vector as adaptee.
* 
* Please see the {@link HList} interface that this class implements
* @author Francesco Barban 
* 
*/
public class ListAdapter implements HList, HCollection
{
	/**
	* The vector backing the list 
	*/
	protected Vector vec = null;
	
	/**
	* <p> 
	* constructs an empty list, based on an empty vector 
	* </p>
	*/
	public ListAdapter()
	{
		vec = new Vector();
	}
	
	/**
	* <p> 
	* Constructs a list containing the elements of the specified collection, in the order they are returned by the collection's iterator.
	* </p>
	* @param c the collection whose elements are to be placed into this list.
	* @throws NullPointerException - if the specified collection is null.
	*/
	public ListAdapter(HCollection c)
	{
		if (c == null)
		{
			throw new NullPointerException();
		}
		HIterator iter = c.iterator();
		vec = new Vector();
		while (iter.hasNext())
		{
			vec.addElement(iter.next());
		}
	}
	
	
	
	
	/**
	* <p> 
	* Inserts the specified element at the specified position in this list. 
	* Shifts the element currently at that position (if any) and any subsequent elements to the right (adds one to their indices).
	* </p>
	* @param index the index at which the object is inserted 
	* @param element object to be added 
	* @throws IndexOutOfBoundsException - if the index is out of range.
	*/
	public void add(int index, Object element) //
	{
		try
		{
			vec.insertElementAt(element, index);
		}
		catch (ArrayIndexOutOfBoundsException e)
		{
			throw new IndexOutOfBoundsException();
		}
		
		return;
	}
	
	/**
	* <p> 
	* Appends the specified element to the end of this list.
	* </p>
	* @param o object to be added 
	* @return true 
	*/
	public boolean add(Object o)
	{
		vec.addElement(o);
		return true;
	}
	
	/**
	* <p> 
	* Appends all of the elements in the specified collection to the end of this list,
	* in the order that they are returned by the specified collection's iterator.
	* The behavior of this operation is unspecified if the specified collection is modified while the operation is in progress.
	* (Note that this will occur if the specified collection is this list, and it's nonempty.)
	* </p>
	* @param c collection to be added 
	* @return true if the list changes because of this method 
	* @throws NullPointerException if the specified collection is null.
	*/
	public boolean addAll(HCollection c)
	{
		if (c==null)
		{
			throw new NullPointerException();
		}
		
		if (c.isEmpty())
		{
			return false;
		}
		
		HIterator iter = c.iterator();
		while (iter.hasNext())
		{
			vec.addElement( iter.next() );
		}
		
		return true;
	}
	
	/**
	* <p> 
	* Inserts all of the elements in the specified collection into this list at the specified position.
	* Shifts the element currently at that position (if any) and any subsequent elements to the right.
	* The new elements will appear in this list in the order that they are returned by the specified collection's iterator.
	* The behavior of this operation is unspecified if the specified collection is modified while the operation is in progress. 
	* (Note that this will occur if the specified collection is this list, and it's nonempty.)
	* </p>
	* @param index the index at which the collection is inserted 
	* @param c collection to be added 
	* @return true if the list changes because of this method 
	* @throws NullPointerException if the specified collection is null.
	* @throws IndexOutOfBoundsException - if the index is out of range.
	*/
	public boolean	addAll(int index, HCollection c) //
	{
		if (index < 0 || index > size())
		{
			throw new IndexOutOfBoundsException();
		}
		
		if (c==null)
		{
			throw new NullPointerException();
		}
		
		if (c.isEmpty())
		{
			return false;
		}
		
		Vector new_vec = new Vector( vec.size() + c.size() ); // making a new one is more efficient than shifting a lot of entries
		int i = 0;
		HIterator iter = c.iterator();
		
		while (i<index)
		{
			new_vec.addElement(vec.elementAt(i));
			i++;
		}
		// i should be = index; index and following must be shifted
		while (iter.hasNext())
		{
			new_vec.addElement( iter.next() );
		}
		i = index; //to make sure, for clarity
		while (i<vec.size())
		{
			new_vec.addElement(vec.elementAt(i));
			i++;
		}
		//replace vec with new_vec
		vec = new_vec;
		return true;
	}
	
	/**
	* <p> 
	* Removes all of the elements from this list. This list will be empty after this call returns.
	* </p>
	*/
	public void clear()
	{
		vec.removeAllElements();
		return;
	}
	
	/**
	* <p> 
	* Returns true if the list contains the specified element 
	* </p>
	* @param o element to look for 
	* @return true if this list contains the specified element
	*/
	public boolean contains(Object o)
	{
		boolean contained = vec.contains(o);
		return contained;
	}
	
	/**
	* <p> 
	* Returns true if this list contains all of the elements of the specified collection.
	* </p>
	* @param c specified collection 
	* @return true if all contained
	* @throws NullPointerException if c is null 
	*/
	public boolean containsAll(HCollection c)
	{
		if (c == null)
		{
			throw new NullPointerException();
		}
		HIterator iter = c.iterator();
		boolean all_present = true;
		while (iter.hasNext() && all_present )
		{
			Object current = iter.next();
			if (!contains(current))
			{
				all_present = false;
			}
		}
		return all_present;
	}
	
	/**
	* <p> 
	* Compares the specified object with this list for equality. 
	* Returns true if and only if the specified object is also a list, 
	* both lists have the same size, and all corresponding pairs of elements in the two lists are equal
	* </p>
	* @param o object to compare
	* @return true if the two lists are equal 
	*/
	public boolean	equals(Object o)
	{
		HIterator o_iter;
		HCollection o_coll;
		if (o instanceof HList)
		{
			o_coll = ((HCollection)o);
			o_iter = o_coll.iterator();
		}
		else
		{
			return false;
		}
		//this and o_coll are both HCollection
		boolean equal = false;
		if ( this.size() == o_coll.size() )
		{
			equal = true;
		}
		HIterator this_iter = this.iterator();
		//I have o_iter from the if 
		Object a;
		Object b;
		while ( equal && this_iter.hasNext() && o_iter.hasNext() )
		{
			a = this_iter.next();
			b = o_iter.next();
			
			if (a==null)
			{
				if (!(b==null))
				{
					equal = false;
				}
			}
			else if (!a.equals(b))
			{
				equal = false;
			}
		}
		
		
		return equal;
		
	}
	
	/**
	* <p> 
	* Returns the element at the specified position in this list
	* </p>
	* @param index position in the list 
	* @return the object at the specified position 
	* @throws IndexOutOfBoundsException  if the index is out of range
	*/
	public Object	get(int index)	//
	{
		try 
		{
			return vec.elementAt(index);
		}
		catch (ArrayIndexOutOfBoundsException e)
		{
			throw new IndexOutOfBoundsException();
		}
	}
	
	/**
	* <p> 
	* Returns the hash code value for this list. 
	* The hash code of a list is defined to be the result of the following calculation:
	* hashCode = 1;
	* Iterator i = list.iterator();
	* while (i.hasNext()) {
    *   Object obj = i.next();
    *   hashCode = 31*hashCode + (obj==null ? 0 : obj.hashCode());
	* }
	* This ensures that list1.equals(list2) implies that list1.hashCode()==list2.hashCode() for any two lists, list1 and list2, as required by the general contract of Object.hashCode.
	* </p>
	* @return the hash code value 
	*/
	public int	hashCode()
	{
		int hashCode = 1;
		HIterator iter = this.iterator();
		Object obj;
		while(iter.hasNext())
		{
			obj = iter.next();
			hashCode = 31*hashCode + (obj==null ? 0 : obj.hashCode());
		}
		
		return hashCode;
	}
	
	/**
	* <p> 
	* Returns the index in this list of the first occurrence of the specified element, or -1 if this list does not contain this element.
	* </p>
	* @param o object to search for 
	* @return  the index in this list of the first occurrence of the specified element, or -1 if this list does not contain this element.
	*/
	public int	indexOf(Object o)
	{
		HIterator iter = this.iterator();
		Object temp;
		int i =0;
		while (iter.hasNext())
		{
			temp = iter.next();
			if(temp==null)
			{
				if (o==null)
				{
					return i;
				}
			}
			else if ( temp.equals(o) )
			{
				return i;
			}
			i++;
			
		}
		
		return -1;
	}
	
	/**
	* <p> 
	* Returns true if this list contains no elements
	* </p>
	* @return true if the list is empty 
	*/
	public boolean	isEmpty()
	{
		boolean empty = vec.isEmpty();
		return empty;
	}
	
	/**
	* <p> 
	* provides an iterator over the elements in this list in proper sequence
	* </p>
	* @return an {@link HIterator} over the elements in this list in proper sequence
	*/
	public HIterator iterator()
	{
		HIterator iter = new ListIteratorAd(0, this);
		return iter;
	}
	
	/**
	* <p> 
	* Returns the index in this list of the last occurrence of the specified element, or -1 if this list does not contain this element
	* </p>
	* @param o object to search for 
	* @return the index in this list of the last occurrence of the specified element, or -1 if this list does not contain this element
	*/
	public int	lastIndexOf(Object o) 
	{
		HIterator iter = this.iterator();
		Object temp;
		int i =0;
		int last = -1;
		while (iter.hasNext())
		{
			temp = iter.next();
			if(temp==null)
			{
				if (o==null)
				{
					last = i;
				}
			}
			else if ( temp.equals(o) )
			{
				last = i;
			}
			i++;
			
		}
		
		return last;
	}
	
	/**
	* <p> 
	* Returns a list iterator of the elements in this list (in proper sequence)
	* </p>
	* @return a {@link HListIterator} of the elements in this list (in proper sequence)
	*/
	public HListIterator listIterator()//
	{
		HListIterator iter =  new ListIteratorAd(0, this);
		return iter;
	}
	
	/**
	* <p> 
	* Returns a list iterator of the elements in this list (in proper sequence), starting at the specified position in this list.
	* The specified index indicates the first element that would be returned by an initial call to the next method
	* An initial call to the previous method would return the element with the specified index minus one.
	* </p>
	* @param index index of first element to be returned from the list iterator (by a call to the next method)
	* @return a list iterator of the elements in this list (in proper sequence), starting at the specified position in this list
	* @throws IndexOutOfBoundsException if the index is out of range 
	*/
	public HListIterator listIterator(int index)//
	{
		HListIterator iter =  new ListIteratorAd(index, this);
		return iter;
	}
	
	/**
	* <p> 
	* Removes the element at the specified position in this list.
	* Shifts any subsequent elements to the left (subtracts one from their indices)
	* Returns the element that was removed from the list.
	* </p>
	* @param index the index of the element to removed
	* @return the element previously at the specified position
	* @throws IndexOutOfBoundsException if the index is out of range 
	*/
	public Object	remove(int index)//
	{
		Object a;
		try 
		{
			a = vec.elementAt(index);
			vec.removeElementAt(index);
		}
		catch ( ArrayIndexOutOfBoundsException e )
		{
			throw new IndexOutOfBoundsException();
		}
		return a;
	}
	
	/**
	* <p> 
	* Removes the first occurrence in this list of the specified element. 
	* If this list does not contain the element, it is unchanged.
	* </p>
	* @param o element to be removed from this list, if present
	* @return true if this list contained the specified element.
	*/
	public boolean	remove(Object o)
	{
		return vec.removeElement(o);
	}
	
	/**
	* <p> 
	* Removes from this list all the elements that are contained in the specified collection
	* </p>
	* @param c collection that defines which elements will be removed from this list.
	* @return true if this list changed as a result of the call.
	* @throws NullPointerException if the specified collection is null.
	*/
	public boolean	removeAll(HCollection c)
	{
		if (c==null)
		{
			throw new NullPointerException();
		}
		boolean changed = false;
		HIterator c_iter = c.iterator();
		Object current;
		while (c_iter.hasNext())
		{
			current = c_iter.next();
			while ( this.remove(current) ) //removes possible multiples of the element
			{
				changed = true;
			}
		}
		
		return changed;
	}
	
	/**
	* <p> 
	* Retains only the elements in this list that are contained in the specified collection
	* </p>
	* @param c collection that defines which elements this set will retain.
	* @return true if this list changed as a result of the call.
	* @throws NullPointerException if the specified collection is null.
	*/
	public boolean	retainAll(HCollection c)
	{
		if (c==null)
		{
			throw new NullPointerException();
		}
		HIterator iter = this.iterator();
		Object current;
		ListAdapter temp = new ListAdapter();
		
		while (iter.hasNext())
		{
			current = iter.next();
			if ( c.contains(current) )
			{
				temp.add(current);
			}
		}
		boolean changed = !this.equals(temp);
		this.vec = temp.vec;
		
		
		return changed;
	}
	
	/**
	* <p> 
	* Replaces the element at the specified position in this list with the specified element (optional operation).
	* </p>
	* @param index index of element to replace.
	* @param element element to be stored at the specified position.
	* @return the element previously at the specified position.
	* @throws IndexOutOfBoundsException if the index is out of range 
	*/
	public Object	set(int index, Object element)//
	{
		Object a = remove(index);
		add(index, element);
		return a;
	}
	
	/**
	* <p> 
	* Returns the number of elements in this list, 
	* uses Vector, which uses array, so it should never be bigger than Integer.MAX_VALUE.
	* </p>
	* @return the number of elements in this list
	*/
	public int	size()
	{
		int sz = vec.size();
		return sz;
	}
	
	/**
	* <p> 
	* Returns a view of the portion of this list between the specified fromIndex, inclusive, and toIndex, exclusive.
	* (If fromIndex and toIndex are equal, the returned list is empty.) 
	* The returned list is backed by this list, so non-structural changes in the returned list are reflected in this list, and vice-versa. 
	* The returned list supports all of the optional list operations supported by this list.
	* The semantics of the list returned by this method become undefined if the backing list (i.e., this list) is structurally modified in any way other than via the returned list. 
	* (Structural modifications are those that change the size of this list, or otherwise perturb it in such a fashion that iterations in progress may yield incorrect results.)<br>
	* (to implement the sublist a package-private SubList class is implemented, all the methods are supposed to be functionally identical to those in this class, adjusting for the limited view)
	* </p>
	* @param fromIndex low endpoint (inclusive) of the subList.
	* @param toIndex high endpoint (exclusive) of the subList.
	* @return a view of the specified range within this list.
	* @throws IndexOutOfBoundsException  for an illegal endpoint index value
	*/
	public HList subList(int fromIndex, int toIndex)//
	{
		//assume no changes to backing list after creation, otherwise undefined behaviour
		HList sub_list = new SubList(this, fromIndex, toIndex);
		
		return sub_list;
	}
	
	/**
	* <p> 
	* Returns an array containing all of the elements in this list in proper sequence. 
	* </p>
	* @return an array containing all of the elements in this list in proper sequence.
	*/
	public Object[] toArray()
	{
		Object[] arr = new Object[vec.size()];
		vec.copyInto(arr);
		
		return arr;
	}
	
	/**
	* <p> 
	* Returns an array containing all of the elements in this list in proper sequence; the runtime type of the returned array is that of the specified array.
	* </p>
	* @param a the array into which the elements of this list are to be stored, if it is big enough; otherwise, a new array of the same runtime type is allocated for this purpose.
	* @return an array containing the elements of this list.
	* @throws NullPointerException if the specified array is null 
	* @throws ArrayStoreException  if the runtime type of the specified array is not a supertype of the runtime type of every element in this list.
	* @throws IllegalArgumentException if the specified array is too small to contain the list, because I was incapable of creating an array of a type detected at runtime
	*/
	public Object[] toArray(Object[] a) //exception if a is small 
	{
		if (a == null)
		{
			throw new NullPointerException("array provided was null");
		}
		
		//if array is big enough for vector
		if (a.length >= this.size())
		{
			int i = 0;
			while (i<this.size())
			{
				a[i] = this.get(i);
				i++;
			}
			if (a.length > this.size()) //equal size is invalid
			{
				a[i] = null;
			}
			
		}
		else // .len < size 
		{
			throw new IllegalArgumentException( " incapable of creating an array of a type detected at runtime " );
		}
		//can't resize a small array 
		//Object[] arr = new Object[vec.size()]; // this wouldn't return an array of the correct type
		//Object[] arr = a.getClass().newInstance(); //this would create an empty array or not work at all 
		
		return a;
	}
	
}

class SubList extends ListAdapter implements HList, HCollection
{
	protected int begin; //included
	protected int end; //excluded 
	//vector vec is inherited
	protected ListAdapter superlist;
	
	protected SubList(ListAdapter backing, int from, int to)
	{
		
		if (from < 0 || to > backing.size() || from > to)
		{
			throw new IndexOutOfBoundsException();
		}
		
		this.vec = backing.vec;
		begin = from;
		end = to;
		superlist = backing;
		
	}
	
	
	protected void grow() //necessary to call sublist on a sublist without breaking
	{
		end++;
		/*
		if ( superlist instanceof SubList )
		{
			SubList temp = (SubList)superlist;
			temp.grow();
		}
		*/
	}
	
	protected void shrink()
	{
		end--;
		/*
		if ( superlist instanceof SubList )
		{
			SubList temp = (SubList)superlist;
			temp.shrink();
		}
		*/
	}
	
	protected boolean checkindex(int index)
	{
		boolean valid =true;
		if (index < begin || index > end)
		{
			valid = false;
		}
		return valid;
	}
	
	
	
	public void add(int index, Object element)
	{
		//bublist index's 0 is "begin"
		int backing_index = begin + index;
		if (!checkindex(backing_index))
		{
			throw new IndexOutOfBoundsException();
		}
		
		//vec.insertElementAt(element, backing_index);
		superlist.add( backing_index, element );
		grow(); //sublist grows
		
	}
	
	public boolean add(Object o)
	{
		//vec.insertElementAt(o, end); //inserting at the end
		superlist.add( end , o);
		grow();
		return true;
	}
	
	public boolean	addAll(int index, HCollection c) //
	{
		int backing_index = begin + index;
		if ( !checkindex(backing_index) )
		{
			throw new IndexOutOfBoundsException();
		}
		
		if (c.isEmpty())
		{
			return false;
		}
		
		// replacing this vector means changes don't reflect on the backing list 
		// method needs to be changed OR needs a way to access the backing list 
		int i = 0;
		HIterator iter = c.iterator();
		//inserting an elem at a time shifts vector, to keep the insertion order the insertion point has to shift too
		Object current;
		while (iter.hasNext())
		{
			current = iter.next();
			//vec.insertElementAt(current, backing_index+i);
			superlist.add(backing_index+i, current);
			i++;
			grow();
		}
		
		return true;
	}
	
	public boolean addAll(HCollection c)
	{
		boolean change = addAll( end-begin , c);
		return change;
	}
	
	public void clear()
	{
		while (end > begin)
		{
			superlist.remove(begin);
			shrink();
		}
	}
	
	public boolean contains(Object o)
	{
		int temp = begin;
		boolean found = false;
		while (temp < end && !found)
		{
			if( o==null )
			{
				if ( superlist.get(temp)==null )
				{
					found = true;
				}
			}
			else if ( o.equals( superlist.get(temp) )  )
			{
				found = true;
			}
			temp++;
		}
		
		return found;
	}
	
	public boolean containsAll(HCollection c) //identical to super 
	{
		if (c == null)
		{
			throw new NullPointerException();
		}
		HIterator iter = c.iterator();
		boolean all_present = true;
		while (iter.hasNext() && all_present )
		{
			Object current = iter.next();
			if (!contains(current))
			{
				all_present = false;
			}
		}
		return all_present;
	}
	
	//public boolean	equals(Object o) //ListAdapter  uses iterators 
	
	public Object	get(int index)	//
	{
		int backing_index = begin + index;
		if (backing_index < begin || backing_index >= end) // check would allow end 
		{
			throw new IndexOutOfBoundsException();
		}
		
		return superlist.get(backing_index);
	}
	
	//public int	hashCode() //uses iterator
	
	//public int	indexOf(Object o) //uses iterator should be inheritable 
	
	
	public boolean	isEmpty()
	{
		return ( begin == end );
	}
	
	public HIterator iterator() 
	{
		HIterator iter = new ListIteratorAd(0, this);
		return iter;
	}
	
	//lastIndexOf uses iterator only, should be inheritable 
	
	public HListIterator listIterator()//
	{
		HListIterator iter =  new ListIteratorAd(0, this); 
		return iter;
	}
	
	public HListIterator listIterator(int index)//
	{
		
		HListIterator iter =  new ListIteratorAd(index, this); // backing index? 
		return iter;
	}
	
	public Object remove(int index)
	{
		Object a = this.get(index); // if invalid get should throw exception 
		//vec.removeElementAt(); //remove references to vec in sublist 
		superlist.remove( begin+index );
		shrink();
		return a;
		
	}
	
	public boolean	remove(Object o)
	{
		boolean found = false;
		
		//find and delete
		HListIterator iter = this.listIterator();
		while (iter.hasNext() && !found )
		{
			if ( o==null )
			{
				if( iter.next()==null )
				{
					found = true;
					iter.remove();
					//no shrink, iter remove calls list remove, which already shrinks the list 
				}
			}
			else if ( o.equals(iter.next()) )
			{
				found = true;
				iter.remove();
				//remove(iter.previousIndex());
				//no shrink, calls list remove, which already shrinks the list 
			}
		}
		return found;
		
	}
	
	//removeAll  uses iterator only, should work once iter does
	
	public boolean	retainAll(HCollection c)
	{
		if (c==null)
		{
			throw new NullPointerException();
		}
		HIterator iter = this.iterator();
		Object current;
		
		boolean changed = false;
		while (iter.hasNext())
		{
			current = iter.next();
			if ( !c.contains(current) )
			{
				iter.remove();
				//shrink not needed iter uses the list's remove method 
				changed = true;
			}
		}
		
		return changed;
	}
	
	//set(index, obj) uses the list's methods 
	
	public int	size()
	{
		return (end - begin);
	}
	
	public HList subList(int fromIndex, int toIndex)
	{
		HList sub_list = new SubList(this, fromIndex, toIndex);
		return sub_list; //needs a way to modify parent sublist 
	}
	
	public Object[] toArray()
	{
		Object[] temp = new Object[this.size()];
		HIterator iter = this.iterator();
		int i = 0;
		while (iter.hasNext())
		{
			temp[i] = iter.next();
			i++;
		}
		return temp;
	}
	
	//other toarray uses iterators, should work fine 
	
	
	
}