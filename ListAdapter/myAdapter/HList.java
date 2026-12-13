package myAdapter;

/**
* HList represents the {@link java.util.List} interface that has to be adapted 
* 
*
* @author Francesco Barban 
* 
*/
public interface HList extends HCollection
{
	
	/**
	* <p> 
	* Inserts the specified element at the specified position in this list (optional operation). 
	* Shifts the element currently at that position (if any) and any subsequent elements to the right (adds one to their indices).
	* </p>
	* @param index the index at which the object is inserted 
	* @param element object to be added 
	* @throws UnsupportedOperationException - if the add method is not supported by this list.
	* @throws ClassCastException - if the class of the specified element prevents it from being added to this list.
	* @throws NullPointerException - if the specified element is null and this list does not support null elements.
	* @throws IllegalArgumentException - if some aspect of the specified element prevents it from being added to this list.
	* @throws IndexOutOfBoundsException - if the index is out of range.
	*/
	void	add(int index, Object element); //
	
	/**
	* <p> 
	* Appends the specified element to the end of this list (optional operation).
	* </p>
	* @param o object to be added 
	* @return true 
	* @throws UnsupportedOperationException - if the add method is not supported by this list.
	* @throws ClassCastException - if the class of the specified element prevents it from being added to this list.
	* @throws NullPointerException - if the specified element is null and this list does not support null elements.
	* @throws IllegalArgumentException - if some aspect of this element prevents it from being added to this list.
	*/
	boolean add(Object o);
	
	/**
	* <p> 
	* Appends all of the elements in the specified collection to the end of this list,
	* in the order that they are returned by the specified collection's iterator (optional operation).
	* The behavior of this operation is unspecified if the specified collection is modified while the operation is in progress.
	* (Note that this will occur if the specified collection is this list, and it's nonempty.)
	* </p>
	* @param c collection to be added 
	* @return true if the list changes because of this method 
	* @throws NullPointerException if the specified collection contains one or more null elements and this list does not support null elements, or if the specified collection is null.
	* @throws IllegalArgumentException - if some aspect of an element in the specified collection prevents it from being added to this list.
	* @throws ClassCastException - if the class of an element in the specified collection prevents it from being added to this list.
	* @throws UnsupportedOperationException - if the addAll method is not supported by this list.
	*/
	boolean addAll(HCollection c);
	
	/**
	* <p> 
	* Inserts all of the elements in the specified collection into this list at the specified position 
	* Shifts the element currently at that position (if any) and any subsequent elements to the right 
	* The new elements will appear in this list in the order that they are returned by the specified collection's iterator.
	* The behavior of this operation is unspecified if the specified collection is modified while the operation is in progress. 
	* (Note that this will occur if the specified collection is this list, and it's nonempty.)
	* </p>
	* @param index the index at which the collection is inserted 
	* @param c collection to be added 
	* @return true if the list changes because of this method 
	* @throws NullPointerException if the specified collection contains one or more null elements and this list does not support null elements, or if the specified collection is null.
	* @throws IllegalArgumentException - if some aspect of an element in the specified collection prevents it from being added to this list.
	* @throws ClassCastException - if the class of an element in the specified collection prevents it from being added to this list.
	* @throws UnsupportedOperationException - if the addAll method is not supported by this list.
	* @throws IndexOutOfBoundsException - if the index is out of range.
	*/
	boolean	addAll(int index, HCollection c); //
	
	/**
	* <p> 
	* Removes all of the elements from this list (optional operation). This list will be empty after this call returns (unless it throws an exception).
	* </p>
	* @throws UnsupportedOperationException - if the clear method is not supported by this list.
	*/
	void	clear();
	
	/**
	* <p> 
	* Returns true if the list contains the specified element 
	* </p>
	* @param o element to look for 
	* @return true if this list contains the specified element
	* @throws ClassCastException - if the type of the specified element is incompatible with this list (optional).
	* @throws NullPointerException - if the specified element is null and this list does not support null elements (optional).
	*/
	boolean	contains(Object o);
	
	/**
	* <p> 
	* Returns true if this list contains all of the elements of the specified collection.
	* </p>
	* @param c specified collection 
	* @return true if all contained
	* @throws NullPointerException if c is null 
	* @throws NullPointerException - if the specified collection contains one or more null elements and this list does not support null elements (optional).
	* @throws ClassCastException - if the types of one or more elements in the specified collection are incompatible with this list (optional).
	*/
	boolean	containsAll(HCollection c);
	
	/**
	* <p> 
	* Compares the specified object with this list for equality. 
	* Returns true if and only if the specified object is also a list, 
	* both lists have the same size, and all corresponding pairs of elements in the two lists are equal
	* </p>
	* @param o object to compare
	* @return true if the two lists are equal 
	*/
	boolean	equals(Object o);
	
	/**
	* <p> 
	* Returns the element at the specified position in this list
	* </p>
	* @param index position in the list 
	* @return the object at the specified position 
	* @throws IndexOutOfBoundsException  if the index is out of range
	*/
	Object get(int index); //
	
	/**
	* <p> 
	* Returns the hash code value for this list. The hash code of a list is defined to be the result of the following calculation:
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
	int	hashCode();
	
	/**
	* <p> 
	* Returns the index in this list of the first occurrence of the specified element, or -1 if this list does not contain this element.
	* </p>
	* @param o object to serch for 
	* @return  the index in this list of the first occurrence of the specified element, or -1 if this list does not contain this element
	* @throws ClassCastException - if the type of the specified element is incompatible with this list (optional).
	* @throws NullPointerException - if the specified element is null and this list does not support null elements (optional).
	*/
	int	indexOf(Object o);//
	
	/**
	* <p> 
	* Returns true if this list contains no elements
	* </p>
	* @return true if the list is empty 
	*/
	boolean	isEmpty();
	
	/**
	* <p> 
	* provides an iterator over the elements in this list in proper sequence
	* </p>
	* @return an iterator over the elements in this list in proper sequence
	*/
	HIterator iterator();
	
	/**
	* <p> 
	* Returns the index in this list of the last occurrence of the specified element, or -1 if this list does not contain this element
	* </p>
	* @param o object to serch for 
	* @return the index in this list of the last occurrence of the specified element, or -1 if this list does not contain this element
	* @throws ClassCastException - if the type of the specified element is incompatible with this list (optional).
	* @throws NullPointerException - if the specified element is null and this list does not support null elements (optional).
	*/
	int	lastIndexOf(Object o);//
	
	/**
	* <p> 
	* Returns a list iterator of the elements in this list (in proper sequence)
	* </p>
	* @return a list iterator of the elements in this list (in proper sequence)
	*/
	HListIterator listIterator();//
	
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
	HListIterator listIterator(int index);//
	
	/**
	* <p> 
	* Removes the element at the specified position in this list (optional operation).
	* Shifts any subsequent elements to the left (subtracts one from their indices)
	* Returns the element that was removed from the list.
	* </p>
	* @param index the index of the element to removed
	* @return the element previously at the specified position
	* @throws UnsupportedOperationException - if the remove method is not supported by this list.
	* @throws IndexOutOfBoundsException if the index is out of range 
	*/
	Object	remove(int index);//
	
	/**
	* <p> 
	* Removes the first occurrence in this list of the specified element (optional operation). 
	* If this list does not contain the element, it is unchanged.
	* </p>
	* @param o element to be removed from this list, if present
	* @return true if this list contained the specified element.
	* @throws ClassCastException - if the type of the specified element is incompatible with this list (optional).
	* @throws NullPointerException - if the specified element is null and this list does not support null elements (optional).
	* @throws UnsupportedOperationException - if the remove method is not supported by this list.
	*/
	boolean	remove(Object o);
	
	/**
	* <p> 
	* Removes from this list all the elements that are contained in the specified collection
	* </p>
	* @param c collection that defines which elements will be removed from this list.
	* @return true if this list changed as a result of the call.
	* @throws UnsupportedOperationException - if the removeAll method is not supported by this list.
	* @throws ClassCastException - if the types of one or more elements in this list are incompatible with the specified collection (optional).
	* @throws NullPointerException - if this list contains one or more null elements and the specified collection does not support null elements (optional).
	* @throws NullPointerException if the specified collection is null.
	*/
	boolean	removeAll(HCollection c);
	
	/**
	* <p> 
	* Retains only the elements in this list that are contained in the specified collection
	* </p>
	* @param c collection that defines which elements this set will retain.
	* @return true if this list changed as a result of the call.
	* @throws UnsupportedOperationException - if the removeAll method is not supported by this list.
	* @throws ClassCastException - if the types of one or more elements in this list are incompatible with the specified collection (optional).
	* @throws NullPointerException - if this list contains one or more null elements and the specified collection does not support null elements (optional).
	* @throws NullPointerException if the specified collection is null.
	*/
	boolean	retainAll(HCollection c);
	
	/**
	* <p> 
	* Replaces the element at the specified position in this list with the specified element (optional operation).
	* </p>
	* @param index index of element to replace.
	* @param element element to be stored at the specified position.
	* @return the element previously at the specified position.
	* @throws UnsupportedOperationException - if the set method is not supported by this list.
	* @throws ClassCastException - if the class of the specified element prevents it from being added to this list.
	* @throws NullPointerException - if the specified element is null and this list does not support null elements.
	* @throws IllegalArgumentException - if some aspect of the specified element prevents it from being added to this list.
	* @throws IndexOutOfBoundsException if the index is out of range 
	*/
	Object	set(int index, Object element);//
	
	/**
	* <p> 
	* Returns the number of elements in this list. If this list contains more than Integer.MAX_VALUE elements, returns Integer.MAX_VALUE.
	* </p>
	* @return the number of elements in this list
	*/
	int	size();
	
	/**
	* <p> 
	* Returns a view of the portion of this list between the specified fromIndex, inclusive, and toIndex, exclusive.
	* (If fromIndex and toIndex are equal, the returned list is empty.) 
	* The returned list is backed by this list, so non-structural changes in the returned list are reflected in this list, and vice-versa. 
	* The returned list supports all of the optional list operations supported by this list.
	* The semantics of the list returned by this method become undefined if the backing list (i.e., this list) is structurally modified in any way other than via the returned list. 
	* (Structural modifications are those that change the size of this list, or otherwise perturb it in such a fashion that iterations in progress may yield incorrect results.)
	* </p>
	* @param fromIndex low endpoint (inclusive) of the subList.
	* @param toIndex high endpoint (exclusive) of the subList.
	* @return a view of the specified range within this list.
	* @throws IndexOutOfBoundsException  for an illegal endpoint index value
	*/
	HList subList(int fromIndex, int toIndex);//
	
	/**
	* <p> 
	* Returns an array containing all of the elements in this list in proper sequence. 
	* </p>
	* @return an array containing all of the elements in this list in proper sequence.
	*/
	Object[] toArray();
	
	/**
	* <p> 
	* Returns an array containing all of the elements in this list in proper sequence; the runtime type of the returned array is that of the specified array.
	* </p>
	* @param a the array into which the elements of this list are to be stored, if it is big enough; otherwise, a new array of the same runtime type is allocated for this purpose.
	* @return an array containing the elements of this list.
	* @throws NullPointerException if the specified array is null 
	* @throws ArrayStoreException  if the runtime type of the specified array is not a supertype of the runtime type of every element in this list.
	*/
	Object[] toArray(Object[] a);
	
}