package myAdapter;

/**
* HCollection represents the java.util Collection interface 
* 
*
* @author Francesco Barban 
* 
*/
public interface HCollection
{
	/**
	* <p> 
	* Ensures that this collection contains the specified element (optional operation).
	* Returns true if this collection changed as a result of the call. 
	* (Returns false if this collection does not permit duplicates and already contains the specified element.)
	* Collections that support this operation may place limitations on what elements may be added to this collection.
	* In particular, some collections will refuse to add null elements, and others will impose restrictions on the type of elements that may be added.
	* Collection classes should clearly specify in their documentation any restrictions on what elements may be added.
	* If a collection refuses to add a particular element for any reason other than that it already contains the element, it must throw an exception (rather than returning false). 
	* This preserves the invariant that a collection always contains the specified element after this call returns.
	* </p>
	* @param o object to be added 
	* @return true if this collection changed as a result of the call
	* @throws UnsupportedOperationException - add is not supported by this collection.
	* @throws ClassCastException - class of the specified element prevents it from being added to this collection.
	* @throws NullPointerException - if the specified element is null and this collection does not support null elements.
	* @throws IllegalArgumentException - some aspect of this element prevents it from being added to this collection.
	*/
	boolean add(Object o);
	
	/**
	* <p> 
	* Adds all of the elements in the specified collection to this collection (optional operation).
	* The behavior of this operation is undefined if the specified collection is modified while the operation is in progress.
	* (This implies that the behavior of this call is undefined if the specified collection is this collection, and this collection is nonempty.)
	* </p>
	* @param c collection to be added 
	* @return true if this collection changed as a result of the call
	* @throws UnsupportedOperationException - if this collection does not support the addAll method.
	* @throws ClassCastException - if the types of one or more elements in this collection are incompatible with the specified collection (optional).
	* @throws NullPointerException - if this collection contains one or more null elements and the specified collection does not support null elements (optional).
	* @throws NullPointerException - if the specified collection is null.
	*/
	boolean addAll(HCollection c);
	
	/**
	* <p> 
	* Removes all of the elements from this collection (optional operation). This collection will be empty after this method returns unless it throws an exception.
	* </p>
	* @throws UnsupportedOperationException - if the clear method is not supported by this collection.
	*/
	void clear();
	
	/**
	* <p> 
	* Returns true if this collection contains the specified element
	* </p>
	* @param o element to look for 
	* @return true if this collection contains the specified element
	* @throws ClassCastException - if the type of the specified element is incompatible with this collection (optional).
	* @throws NullPointerException - if the specified element is null and this collection does not support null elements (optional).
	*/
	boolean	contains(Object o);
	
	/**
	* <p> 
	* Returns true if this collection contains all of the elements in the specified collection.
	* </p>
	* @param c  collection to be checked for containment in this collection.
	* @return true if this collection contains all of the elements in the specified collection
	* @throws ClassCastException - if the types of one or more elements in the specified collection are incompatible with this collection (optional).
	* @throws NullPointerException - if the specified collection contains one or more null elements and this collection does not support null elements (optional).
	* @throws NullPointerException  if the specified collection is null.
	*/
	boolean	containsAll(HCollection c);
	
	/**
	* <p> 
	* Compares the specified object with this collection for equality.
	* </p>
	* @param o Object to be compared for equality with this collection.
	* @return true if the specified object is equal to this collection
	*/
	boolean	equals(Object o);
	
	/**
	* <p> 
	* Returns the hash code value for this collection
	* </p>
	* @return the hash code value 
	*/
	int	hashCode();
	
	/**
	* <p> 
	* Returns true if this collection contains no elements.
	* </p>
	* @return true if this collection contains no elements
	*/
	boolean	isEmpty();
	
	/**
	* <p> 
	* Returns an {@link HIterator} over the elements in this collection. 
	* There are no guarantees concerning the order in which the elements are returned (unless this collection is an instance of some class that provides a guarantee).
	* </p>
	* @return an {@link HIterator} over the elements in this collection
	*/
	HIterator iterator();
	
	/**
	* <p> 
	* Removes a single instance of the specified element from this collection, if it is present (optional operation). 
	Returns true if this collection contained the specified element (or equivalently, if this collection changed as a result of the call).
	* </p>
	* @param o element to be removed from this collection, if present.
	* @return true if this collection changed as a result of the call.
	* @throws ClassCastException - if the type of the specified element is incompatible with this collection (optional).
	* @throws NullPointerException - if the specified element is null and this collection does not support null elements (optional).
	* @throws UnsupportedOperationException - remove is not supported by this collection.
	*/
	boolean	remove(Object o);
	
	/**
	* <p> 
	* Removes all this collection's elements that are also contained in the specified collection (optional operation).
	* After this call returns, this collection will contain no elements in common with the specified collection.
	* </p>
	* @param c  elements to be removed from this collection.
	* @return true if this collection changed as a result of the call
	* @throws UnsupportedOperationException - if the removeAll method is not supported by this collection.
	* @throws ClassCastException - if the types of one or more elements in this collection are incompatible with the specified collection (optional).
	* @throws NullPointerException - if this collection contains one or more null elements and the specified collection does not support null elements (optional).
	* @throws NullPointerException if the specified collection is null.
	*/
	boolean	removeAll(HCollection c);
	
	/**
	* <p> 
	* Retains only the elements in this collection that are contained in the specified collection (optional operation). 
	* </p>
	* @param c  elements to be retained in this collection.
	* @return true if this collection changed as a result of the call
	* @throws UnsupportedOperationException - if the retainAll method is not supported by this Collection.
	* @throws ClassCastException - if the types of one or more elements in this collection are incompatible with the specified collection (optional).
	* @throws NullPointerException - if this collection contains one or more null elements and the specified collection does not support null elements (optional).
	* @throws NullPointerException if the specified collection is null.
	*/
	boolean	retainAll(HCollection c);
	
	/**
	* <p> 
	* Returns the number of elements in this collection
	* If this collection contains more than Integer.MAX_VALUE elements, returns Integer.MAX_VALUE.
	* </p>
	* @return the number of elements in this collection
	*/
	int	size();
	
	/**
	* <p> 
	* Returns an array containing all of the elements in this collection. 
	* If the collection makes any guarantees as to what order its elements are returned by its iterator, this method must return the elements in the same order.
	* The returned array will be "safe" in that no references to it are maintained by this collection.
	* </p>
	* @return an array containing all of the elements in this collection
	*/
	Object[] toArray();
	
	/**
	* <p> 
	* Returns an array containing all of the elements in this collection; the runtime type of the returned array is that of the specified array.
	* If the collection fits in the specified array, it is returned therein.
	* Otherwise, a new array is allocated with the runtime type of the specified array and the size of this collection.<br>
	* If this collection fits in the specified array with room to spare (i.e., the array has more elements than this collection), the element in the array immediately following the end of the collection is set to null.
	* This is useful in determining the length of this collection only if the caller knows that this collection does not contain any null elements.)
	* If this collection makes any guarantees as to what order its elements are returned by its iterator, this method must return the elements in the same order.
	* </p>
	* @param a  the array into which the elements of this collection are to be stored, if it is big enough; otherwise, a new array of the same runtime type is allocated for this purpose.
	* @return an array containing the elements of this collection
	* @throws NullPointerException if the specified array is null 
	* @throws ArrayStoreException  the runtime type of the specified array is not a supertype of the runtime type of every element in this collection.
	*/
	Object[] toArray(Object[] a);
	
	
}