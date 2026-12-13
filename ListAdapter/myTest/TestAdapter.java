package myTest;

import org.junit.Test;
import org.junit.Before;
import org.junit.After;
import static org.junit.Assert.assertEquals;
import myAdapter.*;
import java.util.NoSuchElementException;

/**
* <b>Summary</b> <br>
* The TestAdapter class is a Test Case.
* This test case was used while developing the {@link ListAdapter} class, using the Test Driven Development method,
* some modifications were made after the code was apparently completed, to better check the accuracy of the implementation.<br>
*
* <b>Test Case Design</b><br>
* This test case was coded while developing the associated class, each test being a benchmark for the next function to be implemented.
* Ulterior modifications were made to better ensure correct functionment of some methods.
* These tests attempt to emulate possible ways in which an user might want to utilise the class .
*
* @author Francesco Barban 
*/
public class TestAdapter
{
	/**
	* <p> 
	* Not meant to be used.
	* </p>
	*/
	public TestAdapter()
	{
		//empty
	}
	
	/**
	* This is the main ListAdapter manipulated in following tests.
	*/
	ListAdapter z = null;

	/**
	* Before each Test, the ListAdapter z is initialised.
	*/
	@Before
	public void setup()
	{
		z = new ListAdapter();
		
		assertEquals("size = 0", z.size(),0);
	}
	
	/**
	* <p>
	* <b>Test 1</b> <br>
	* <b>Summary</b> <br>
	* This is a very simple test, it only checks if the List is empty. <br>
	* </p> 
	* <b>Test Mehod Design</b><br>
	* A straightforward test, meant mainly to check if tests could be ran at all<br>
	* <b>Test Description</b><br>
	* z.isEmpty is called on a supposedly empty list, it should return true <br>
	* <b>Pre-Condition</b><br>
	* The z list is empty. <br>
	* <b>Post-Condition</b><br>
	* The z list is empty. <br>
	* <b>Expected Results</b><br>
	* Test passes, list is unchanged and empty. <br>
	*/
	@Test
	public void empty()
	{
		//
		assertEquals("empty?", z.isEmpty(), true);
	}
	
	/**
	* <p>
	* <b>Test 2</b> <br>
	* <b>Summary</b> <br>
	* This is a simple test, it attempts to insert 3 elements. <br>
	* </p> 
	* <b>Test Mehod Design</b><br>
	* This test checks the add(obj) and add(index, obj) methods <br>
	* <b>Test Description</b><br>
	* It adds an element (6) and checks if the list is no longer empty, then if its size equals 1.
	* It adds a "null" element and checks if the list size equals 2, showing the list can contain null.
	* It then adds a (7) at index 1, and checks if size is 3.
	* It then attempts to add a (0) at index 99, expecting the method to throw an exception<br>
	* <b>Pre-Condition</b><br>
	* The z list is empty. <br>
	* <b>Post-Condition</b><br>
	* list z contains [6,7,null] <br>
	* <b>Expected Results</b><br>
	* the elements are added and each increases the size by 1. IndexOutOfBoundsException is thrown. <br>
	*/
	@Test (expected=IndexOutOfBoundsException.class)
	public void add_one() 
	{
		boolean added = z.add(6);
		assertEquals("aggiunto?", z.isEmpty(), false);
		assertEquals("aggiunto?", added, true);
		
		z.add(null);
		assertEquals("size ", z.size(),2);
		
		z.add(1, 7);
		assertEquals("size ", z.size(),3);
		
		z.add(99, 0);
	}
	
	/**
	* <p>
	* <b>Test 3</b><br>
	* <b>Summary</b> <br>
	* In this test, different list configurations are copied into different arrays.<br>
	* </p> 
	* <b>Test Mehod Design</b><br>
	* This test displays the toArray,clear, get methods.<br>
	* <b>Test Description</b><br>
	* 7 is added to z, z is copied in an Object[] c, the array contains 7 in [0].<br>
	* z is cleared, 9 strings (each one letter long) are added to z. z is copied into a String[] of size 10. It should contain the same 9 strings and null. <br>
	* null is assigned to c. A copy of z into a null pointer "array" c is attempted, exception expected.<br>
	* c is now a new Object[], smaller than z. I attempt to copy z in c, as my implementation is unable to create an array of a type detected at runtime, an exception is thrown.<br>
	* ListAdapter x is initialised, containing 5 integers. Attempting to copy x in a String array throws an exception. All exceptions are caught for this test.
	* Copying it into a Integer[] b works, and indexes from 5 onward (9 max in my test) are null.<br>
	* <b>Pre-Condition</b><br>
	* The z list is empty.<br>
	* <b>Post-Condition</b><br>
	* z contains 9 strings; x contains 5 integers; c is an empty Object[], smaller than z; b contains x's integers and null; a contains z's Strings and null.<br>
	* <b>Expected Results</b><br>
	* toArray successfully copies z in a and x in b, throws the correct exception for each invalid operation.<br>
	*/
	@Test
	public void copy_in_array()
	{
		z.add(7);
		Object[] c = z.toArray();
		assertEquals("copied?", c[0], 7);
		
		z.clear();
		String[] a = new String[10];
		String s = "abcdefghi";
		int i=0;
		while (i<9)
		{
			z.add( s.charAt(i) +"");
			i++;
		}
		assertEquals("type", true, z.get(0) instanceof String);
		
		
		a = (String[]) z.toArray(a);
		assertEquals("array type", true, a instanceof String[]);
		i=0;
		while (i<a.length-1)
		{
			assertEquals("array content", a[i], z.get(i));
			i++;
		}
		assertEquals("array ends in null if possible", a[i], null);
		
		c = null;
		try 
		{
			a=(String[]) z.toArray(c); //copying a null array
		}
		catch (NullPointerException e)
		{
			boolean check = e instanceof NullPointerException;
			assertEquals("exception?", true, check);
		}
		
		c = new Object[8];
		try 
		{
			c = z.toArray(c); //copy in a small array
		}
		catch (IllegalArgumentException e)
		{
			boolean check = e instanceof IllegalArgumentException;
			assertEquals("exception?", true, check);
		}
		
		ListAdapter x = new ListAdapter();
		for (i =0; i<5; i++)
		{
			x.add(i);
		}
		assertEquals("size?", x.size(), 5);
		try 
		{
			x.toArray(a); //copy in an array of incompatible type (int in String ) 
		}
		catch (ArrayStoreException e)
		{
			boolean check = e instanceof ArrayStoreException;
			assertEquals("exception?", true, check);
		}
		
		Integer[] b = new Integer[10];
		x.toArray(b);
		assertEquals("contains int?", (int)b[0], 0);
		assertEquals("array ends in null if possible", b[5], null);
		assertEquals("array ends in null if possible", b[6], null);
		assertEquals("array ends in null if possible", b[9], null);
		
		
	}
	
	/**
	* <p>
	* <b>Test 4</b><br>
	* <b>Summary</b> <br>
	* In this test, elements are added and removed.<br>
	* </p> 
	* <b>Test Mehod Design</b><br>
	* This method tests the remove(obj) and remove(index) methods<br>
	* <b>Test Description</b><br>
	* An Object is added to the list (7, an integer in my case) and removed, the method should return true. Then the same removal is attempted again, this time returning false. 
	* null is added to the list and removed. An Object is added again and removed with remove(index=0), the method returns the removed Object.  <br>
	* <br>
	* <b>Pre-Condition</b><br>
	* The z list is empty.<br>
	* <b>Post-Condition</b><br>
	* The z list is empty.<br>
	* <b>Expected Results</b><br>
	* Some elements are added and removed, leaving the list empty again. z.remove(obj) returns the correct boolean, z.remove(int) returns the removed object.<br>
	*/
	@Test
	public void remove_item()
	{
		int i = 7;
		z.add(i);
		Object prova = i;
		
		boolean removed = z.remove(prova);
		assertEquals("removed?", removed, true);
		
		removed = z.remove(prova);
		assertEquals("removed?", false, removed);
		
		prova = null;
		z.add(null);
		removed = z.remove(prova);
		assertEquals("removed?", removed, true);
		
		assertEquals("removed?", z.isEmpty(), true);
		
		z.add(i);
		prova = z.remove(0);
		assertEquals("removed?", prova, 7);
		assertEquals("removed?", z.isEmpty(), true);
	}
	
	/**
	* <p>
	* <b>Test 5</b><br>
	* <b>Summary</b> <br>
	* In this test, elements are added to a list and an iterator iterates through them.<br>
	* </p> 
	* <b>Test Mehod Design</b><br>
	* This test is meant to check the hasNext() and next() iterator functionalities.<br>
	* <b>Test Description</b><br>
	* Some elements are added to z (in my case numbers from 0 to 19), then an iterator iterates through the list, returning the elements in the correct order.<br>
	* <b>Pre-Condition</b><br>
	* The z list is empty.<br>
	* <b>Post-Condition</b><br>
	* The z list contains numbers from 0 to 19, iterator is at the end of the list.<br>
	* <b>Expected Results</b><br>
	* The iterator returns the elements in proper order.<br>
	*/
	@Test
	public void iterate_through()
	{
		int i;
		int j;
		for (i =0; i<20; i++)
		{
			z.add(i);
		}
		assertEquals("size?", z.size(), 20);
		
		HIterator iter = z.iterator();
		i=0;
		j=0;
		while (iter.hasNext())
		{
			j= (int) iter.next(); //cast because I know in this test I only ever put int in the list
			assertEquals("expected value?", j, i);
			i++;
		}
		assertEquals("end?", false, iter.hasNext());
	}
	
	/**
	* <p>
	* <b>Test 6</b><br>
	* <b>Summary</b> <br>
	* In this test, elements are added to a list and a list iterator iterates through them backwards.<br>
	* </p> 
	* <b>Test Mehod Design</b><br>
	* This test is meant to check the hasPrevious() and previous() methods. <br>
	* <b>Test Description</b><br>
	* Some elements are added to z (in my case numbers from 0 to 19), then an iterator iterates through the list backwards, returning the elements in the reverse order.<br>
	* <b>Pre-Condition</b><br>
	* The z list is empty.<br>
	* <b>Post-Condition</b><br>
	* The z list contains numbers from 0 to 19, iterator is at the beginning of the list.<br>
	* <b>Expected Results</b><br>
	* The iterator returns the elements in reverse order.<br>
	*/
	@Test
	public void iterate_backwards()
	{
		int i;
		int j;
		for (i =0; i<20; i++)
		{
			z.add(i);
		}
		assertEquals("size?", z.size(), 20);
		
		HListIterator iter;
		iter = z.listIterator(i);
		
		while (iter.hasPrevious())
		{
			i--;
			j= (int) iter.previous(); //cast because I know in this test I only ever put int in the list
			assertEquals("expected value?", j, i);
			
		}
		
	}
	
	/**
	* <p>
	* <b>Test 7</b><br>
	* <b>Summary</b> <br>
	* In this test there is an attempt to initialise an iterator with an invalid index.<br>
	* </p> 
	* <b>Test Mehod Design</b><br>
	* This method tries to make sure iteraors can only be initialised to a valid index.<br>
	* <b>Test Description</b><br>
	* Some elements are added to z (in my case numbers from 0 to 19), then the listIterator(index) method is called, with index bigger than z's size.<br>
	* <b>Pre-Condition</b><br>
	* The z list is empty.<br>
	* <b>Post-Condition</b><br>
	* The z list contains numbers from 0 to 19.<br>
	* <b>Expected Results</b><br>
	* The method throws IndexOutOfBoundsException.<br>
	*/
	@Test (expected=IndexOutOfBoundsException.class)
	public void iterator_indexOutOfBounds()
	{
		int i;
		int j;
		for (i =0; i<20; i++)
		{
			z.add(i);
		}
		assertEquals("size?", z.size(), 20);
		
		HListIterator iter = z.listIterator(100); //any number significantly bigger than 20, the expected size
		
	}
	
	/**
	* <p>
	* <b>Test 8</b><br>
	* <b>Summary</b> <br>
	* In this test an iterator goes out of range with next() and previous(). <br>
	* </p> 
	* <b>Test Mehod Design</b><br>
	* This method tries to make sure iteraors throw the correct exception when going out of range.<br>
	* <b>Test Description</b><br>
	* Some elements are added to z (in my case numbers from 0 to 19), then a HListIterator is created with listIterator(). 
	* Using a while(true) cycle next() is called until it throws an exception that gets caught, another cycle does the same but with previous.<br>
	* <b>Pre-Condition</b><br>
	* The z list is empty.<br>
	* <b>Post-Condition</b><br>
	* The z list contains numbers from 0 to 19.<br>
	* <b>Expected Results</b><br>
	* The method throws NoSuchElementException.<br>
	*/
	@Test (expected=NoSuchElementException.class)
	public void iterator_nosuchelem()
	{
		int i;
		int j;
		for (i =0; i<20; i++)
		{
			z.add(i);
		}
		assertEquals("size?", z.size(), 20);
		
		HListIterator iter = z.listIterator();
		while (true)
		{
			
			try
			{
				iter.next();
			}
			catch (NoSuchElementException e)
			{
				while (true)
				{
					iter.previous();
				}
			}
		}
		
	}
	
	/**
	* <p>
	* <b>Test 9</b><br>
	* <b>Summary</b> <br>
	* In this test an iterator moves forwards and backwards on a list, removing its elements.<br>
	* </p> 
	* <b>Test Mehod Design</b><br>
	* This test is meant to check the iterator.remove() method.<br>
	* <b>Test Description</b><br>
	* Some elements are added to z (in my case numbers from 0 to 9), then a HListIterator is created with listIterator(). 
	* next() and remove() are called in repeatedly, until it gets to the end of the list. By this point the list should be empty. <br>
	* The same elements are added back to the list, listIterator is overwritten with z.listIterator(z.size()), so that it is at the end of the list 
	* (necessary because the list was modified without the iterator). previous() and remove() are called in repeatedly, until it gets to the beginning of the list.
	* By this point the list should be empty. <br>
	* <b>Pre-Condition</b><br>
	* The z list is empty.<br>
	* <b>Post-Condition</b><br>
	* The z list is empty again.<br>
	* <b>Expected Results</b><br>
	* size begins at 0, goes to 10 after adding elements, back to zero removing iterating forwards, back to 10 and back to zero removing iterating backwards.<br>
	*/
	@Test 
	public void iterator_remove()
	{
		int i;
		int j;
		for (i =0; i<10; i++)
		{
			z.add(i);
		}
		assertEquals("size?", z.size(), 10);
		
		HListIterator iter = z.listIterator();
		while (iter.hasNext())
		{
			j = (int)iter.next();
			iter.remove();
			//System.out.println(j);
		}
		assertEquals("size?", 0, z.size());
		for (i =0; i<10; i++)
		{
			z.add(i);
		}
		assertEquals("size?", z.size(), 10);
		iter = z.listIterator(10);
		while (iter.hasPrevious())
		{
			j = (int)iter.previous();
			iter.remove();
			//System.out.println(j);
		}
		assertEquals("size?", 0, z.size());
		
	}
	
	
	/**
	* <p>
	* <b>Test 10</b><br>
	* <b>Summary</b> <br>
	* In this test an iterator sets some elements to a different value.<br>
	* </p> 
	* <b>Test Mehod Design</b><br>
	* This test is meant to check the iterator.set() method.<br>
	* <b>Test Description</b><br>
	* Some elements are added to z (in my case numbers from 0 to 9), then a HListIterator is created with listIterator(). 
	* while iterating through the list, the iterator sets every element on an even numbered position to double their value.<br>
	* <b>Pre-Condition</b><br>
	* The z list is empty.<br>
	* <b>Post-Condition</b><br>
	* The z list contains numbers from 0 to 9, but even numbers are replaced by their double ( 2 with 4, 8 with 16, etc.).<br>
	* <b>Expected Results</b><br>
	* Numbers are in the expected position, as described above, set() didn't mess with the iterator index nor the insertion position. <br>
	*/
	@Test 
	public void iterator_set()
	{
		int i;
		int j;
		for (i =0; i<10; i++)
		{
			z.add(i);
		}
		assertEquals("size?", z.size(), 10);
		
		HListIterator iter = z.listIterator();
		for (i=0; i<10; i++)
		{
			j = (int)iter.next();
			if (i%2 ==0)
			{
				iter.set(2*i);
				iter.set(2*i); //set again shouldn't give issues 
			}
			//System.out.println(j);
		}
		for (i=0; i<10; i++)
		{
			if (i%2==0)
			{
				assertEquals("check element?", 2*i, z.get(i));
			}
			else
			{
				assertEquals("check element?", i, z.get(i));
			}
		}
		
		/*
		while (iter.hasPrevious())
		{
			System.out.println(iter.previous());
		}
		*/
		
	}
	
	
	/**
	* <p>
	* <b>Test 11</b><br>
	* <b>Summary</b> <br>
	* In this test a list is created by passing a collection as parameter for the constructor.<br>
	* </p> 
	* <b>Test Mehod Design</b><br>
	* This test is meant to check the ListAdapter(Collection c) constructor method.<br>
	* <b>Test Description</b><br>
	* Some elements are added to z (in my case numbers from 0 to 19), then z is passed as parameter for the constructor of the list x.<br>
	* <b>Pre-Condition</b><br>
	* The z list is empty.<br>
	* <b>Post-Condition</b><br>
	* The z and x lists contain numbers from 0 to 19.<br>
	* <b>Expected Results</b><br>
	* z and x are equal, each of the elements is equal to the other at the same index.<br>
	*/
	@Test 
	public void collection_constructor()
	{
		int i;
		for (i =0; i<20; i++)
		{
			z.add(i);
		}
		assertEquals("size?", z.size(), 20);
		
		ListAdapter x = new ListAdapter(z);
		assertEquals("size?", x.size(), 20);
		for (i =0; i<20; i++)
		{
			assertEquals("equal element?", z.get(i), x.get(i));
		}
		assertEquals("equal?", z, x);
		
	}
	
	/**
	* <p>
	* <b>Test 12</b><br>
	* <b>Summary</b> <br>
	* In this test the elements of another list are added to z.<br>
	* </p> 
	* <b>Test Mehod Design</b><br>
	* This test is meant to check the addAll(index, coll) and addAll(coll) methods.<br>
	* <b>Test Description</b><br>
	* Some elements are added to z (in my case numbers from 0 to 19), the x list is created, it also contains some elements (in my case 0,1,2,3,4). 
	* x is inserted in z, at one of its inner indexes (7 in my case). x is then appended to the end of the list.<br>
	* <b>Pre-Condition</b><br>
	* The z list is empty.<br>
	* <b>Post-Condition</b><br>
	* z contains the numbers from 0 to 6, the elements in x, the numbers from 7 to 19, elements of x again. x contains [0 1 2 3 4]. <br>
	* <b>Expected Results</b><br>
	* The list's size varies as one would expect, increasing by x.size() each time x is added. (from 20, to 25, to 30)<br>
	*/
	@Test (expected=IndexOutOfBoundsException.class) 
	public void list_add_all()
	{
		int i;
		int j;
		for (i =0; i<20; i++)
		{
			z.add(i);
		}
		assertEquals("size?", z.size(), 20);
		
		ListAdapter x = new ListAdapter();
		for (i =0; i<5; i++)
		{
			x.add(i);
		}
		assertEquals("size?", x.size(), 5);
		
		/*
		HListIterator iter;
		HListIterator iter_x;
		iter = z.listIterator();
		iter_x = x.listIterator();
		*/
		
		int expected_size = z.size() + x.size(); //20+5
		i = 7; //index of insertion
		z.addAll(i, x);
		
		assertEquals("correct insertion?", z.get(i) , x.get(0));
		assertEquals("expected size?", expected_size, z.size());
		
		
		expected_size = expected_size + x.size();//25+5
		z.addAll(x);
		assertEquals("correct insertion?", z.get(25) , x.get(0)); //
		assertEquals("expected size?", expected_size, z.size());
		
		i = 31; //index of insertion
		z.addAll(i, x);
		
	}
	
	/**
	** <p>
	* <b>Test 13</b><br>
	* <b>Summary</b> <br>
	* In this test the z list is checked for equivalence with some objects.<br>
	* </p> 
	* <b>Test Mehod Design</b><br>
	* This test is meant to check the equals(obj) method.<br>
	* <b>Test Description</b><br>
	* Some elements are added to z (in my case numbers from 0 to 19), the same is done for list x. 
	* The z list os then checked for equivalence with an integer, null, x and itself. the hashCode for z and x is calculated.
	* x is cleared and numbers from 10 to 29 are added to it. z is checked for equivalence with x.
	* Lists z and x are cleared and the same amount of null elements are added to both, they are then checked again.<br>
	* <b>Pre-Condition</b><br>
	* The z list is empty.<br>
	* <b>Post-Condition</b><br>
	* z and x contain null the same amount of times (10 here).<br>
	* <b>Expected Results</b><br>
	* z is not equal to the integer and null, it is equal to x and itself. The hashcodes are equal. z and the changed x are not equal, the lists containing null are equal.<br>
	*/
	@Test
	public void list_equals()
	{
		int i;
		int j;
		for (i =0; i<20; i++)
		{
			z.add(i);
		}
		assertEquals("size?", z.size(), 20);
		
		ListAdapter x = new ListAdapter();
		for (i =0; i<20; i++)
		{
			x.add(i);
		}
		assertEquals("size?", x.size(), 20);
		
		j = 9; 
		boolean identical;
		
		identical = z.equals(j);
		assertEquals("equal to int?", false, identical);
		
		Object prova = null;
		identical = z.equals(prova);
		assertEquals("equal to null?", false, identical);
		
		
		identical = z.equals(x);
		assertEquals("equal to other list?", true, identical);
		//testing hashcodes too 
		identical = ( z.hashCode() == x.hashCode() );
		assertEquals("equal hashes?", true, identical);
		
		identical = z.equals(z);
		assertEquals("equal to itself?", true, identical);
		
		x.clear();
		assertEquals("cleared?", 0, x.size());
		for (i =0; i<20; i++)
		{
			x.add(i+10);
			
		}
		assertEquals("size?", x.size(), 20);
		identical = z.equals(x);
		assertEquals("equal to different list?", false, identical);
		
		z.clear();
		x.clear();
		for (i =0; i<10; i++)
		{
			z.add(null);
			x.add(null);
		}
		assertEquals("contains null?", true, z.contains(null));
		identical = z.equals(x);
		assertEquals("null list equal to null list?", true, identical);
		
	}
	
	/**
	* <p>
	* <b>Test 14</b><br>
	* <b>Summary</b> <br>
	* In this test, the elements from a collection are removed from the list z.<br>
	* </p> 
	* <b>Test Mehod Design</b><br>
	* This test is meant to check the removeAll() method.<br>
	* <b>Test Description</b><br>
	* Numbers from 0 to 19 are added to z, twice each. x contains [0 1 2 3 4]. Elements in x are removed from z. 
	* x is cleared and a number not in z is added to it (999 in this case). Elements in x are removed from z. <br>
	* <b>Pre-Condition</b><br>
	* The z list is empty.<br>
	* <b>Post-Condition</b><br>
	* List z contains numbers from 5 to 19, each twice. x contains a number outside that range (999). <br>
	* <b>Expected Results</b><br>
	* All elements shared with x are removed from z, z.size() decreases accordingly (=30), attempting to remove an element that's not present doesn't change the list.<br>
	*/
	@Test
	public void list_remove_all()
	{
		int i;
		int j;
		for (i =0; i<20; i++)
		{
			z.add(i);
			z.add(i);
		}
		assertEquals("size?", z.size(), 40);
		
		ListAdapter x = new ListAdapter();
		for (i =0; i<5; i++)
		{
			x.add(i);
		}
		assertEquals("size?", x.size(), 5);
		
		boolean modified = z.removeAll(x);
		assertEquals("size?", 30, z.size()); //rimossi 2 volte gli elementi in x
		assertEquals("modified?", true, modified);
		x.clear();
		x.add(999);
		modified = z.removeAll(x);
		assertEquals("modified?", false, modified);
		
	}
	
	/**
	* <p>
	* <b>Test 15</b><br>
	* <b>Summary</b> <br>
	* In this test, all elements but those in a specified collection are removed from the list z.<br>
	* </p> 
	* <b>Test Mehod Design</b><br>
	* This test is meant to check the retainAll(), contains() and containsAll() methods.<br>
	* <b>Test Description</b><br>
	* Numbers from 0 to 19 are added to z, twice each. x contains [0 1 2 3 4]. All elements in z but those also contained in x are removed.
	* z.retainsAll(z) shouldn't change the list. List x is then cleared, z.retainAll(x) is called, it should clear z too. 
	* Some elements ([0 1 2 3 4]) and null are added to z, null and one of the other elements (1) are added to x. z.retainAll(x) is called. <br>
	* <b>Pre-Condition</b><br>
	* The z list is empty.<br>
	* <b>Post-Condition</b><br>
	* Lists z and x both contain 1 and null.<br>
	* <b>Expected Results</b><br>
	* All elements not shared with x are removed from z, z.size() decreases accordingly (=10), 
	* z contained all of x's elements. A list retaining itself changes nothing. After clearing x z.retainAll(x) clears z.
	* 1 and null are successfully retained in z.<br>
	*/
	@Test
	public void list_retain_all()
	{
		int i;
		int j;
		for (i =0; i<20; i++)
		{
			z.add(i);
			z.add(i);
		}
		assertEquals("size?", z.size(), 40);
		
		ListAdapter x = new ListAdapter();
		for (i =0; i<5; i++)
		{
			x.add(i);
		}
		assertEquals("size?", x.size(), 5);
		
		boolean modified = z.retainAll(x);
		assertEquals("size?", 10, z.size()); 
		assertEquals("modified?", true, modified);
		j = 0;
		while ( j<x.size() )
		{
			modified = z.contains(x.get(j)); // contained , new bool var not created 
			assertEquals("contained?", true, modified);
			j++;
		}
		modified = z.containsAll(x);
		assertEquals("contained?", true, modified);
		
		x.clear();
		
		modified = z.retainAll(z);
		assertEquals("modified?", false, modified);
		
		z.retainAll(x);
		assertEquals("modified?", 0, z.size());
		
		for (i =0; i<5; i++)
		{
			z.add(i);
		}
		z.add(null);
		x.add(1);
		x.add(null);
		z.retainAll(x);
		assertEquals("size?", z.size(), 2);
		
	}
	
	/**
	* <p>
	* <b>Test 16</b><br>
	* <b>Summary</b> <br>
	* In this test we look for the index of known elements in a list.<br>
	* </p> 
	* <b>Test Mehod Design</b><br>
	* This test is meant to check the indexOf() and lastIndexOf() methods.<br>
	* <b>Test Description</b><br>
	* Numbers from 0 to 19 and from 20 to 1 are added to z. The first and last index of some elements are checked. 
	* The second copy of one of the elements that appear twice ( 2 in this case) is replaced (by 67 in this case), null is added twice. <br>
	* <b>Pre-Condition</b><br>
	* The z list is empty.<br>
	* <b>Post-Condition</b><br>
	* Lists contains numbers from 0 to 19 and from 20 to 1, one instance of 2 is replaced , 2 nulls.  <br>
	* <b>Expected Results</b><br>
	* Methods indexOf() and lastIndexOf() return the expected index. They return -1 when the element is absent.<br>
	*/
	@Test
	public void indexOf()
	{
		int i;
		int j;
		for (i =0; i<20; i++)
		{
			z.add(i);
			z.add(20-i);
			
		}
		assertEquals("size?", z.size(), 40);
		
		int index = z.indexOf(5);
		assertEquals("index?", 10, index);
		
		index = z.indexOf(2);
		assertEquals("index?", 4, index);
		
		index = z.lastIndexOf(2);
		assertEquals("index?", 37, index);
		
		Object prova = z.set(index, 67);
		index = z.lastIndexOf(2);
		assertEquals("index?", 4, index);
		
		z.add(null);
		z.add(null);
		index = z.indexOf(null);
		assertEquals("index?", 40, index);
		
		index = z.lastIndexOf(null);
		assertEquals("index?", 41, index);
		
		index = z.indexOf("not here");
		assertEquals("index?", -1, index);
		index = z.lastIndexOf("not here");
		assertEquals("index?", -1, index);
		
	}
	
	
	/**
	* <p>
	* <b>Test 17</b><br>
	* <b>Summary</b> <br>
	* In this test some methods are called on a sublist.<br>
	* </p> 
	* <b>Test Mehod Design</b><br>
	* This test is meant to check the subList() method (and class), and call some of its basic commands.<br>
	* <b>Test Description</b><br>
	* Numbers from 0 to 19 are added to z, twice each. x contains [0 1 2 3 4]. Sublist sub is backed by z, an element ("twenty" string) and x (twice) are added to sub. 
	* sub is checked for elements of its backing list. sub is cleared and overwritten by another sublist, a different section view of z. containsAll and get are called.<br>
	* <b>Pre-Condition</b><br>
	* The z list is empty.<br>
	* <b>Post-Condition</b><br>
	* The view covered by sub at first is erased from z, x contains [0 1 2 3 4]. <br>
	* <b>Expected Results</b><br>
	* The changes of the sublist are reflected on the backing list. Trying to access an element out of the view from the sublist throws an exception (caught). <br>
	*/
	@Test
	public void list_sublist_1()
	{
		int i;
		int j;
		boolean check;
		for (i =0; i<20; i++)
		{
			z.add(i);
			z.add(i);
		}
		assertEquals("size?", z.size(), 40);
		
		ListAdapter x = new ListAdapter();
		for (i =0; i<5; i++)
		{
			x.add(i);
		}
		assertEquals("size?", x.size(), 5);
		
		HIterator iter;
		HList sub;
		iter = z.iterator();
		
		sub = z.subList(10, 20); //create sublist , add(obj), addall(c) 
		sub.add("twenty");
		sub.addAll(1, x);
		assertEquals("modified?", 40+1+5, z.size());
		
		sub.addAll(x);
		assertEquals("modified?", 46+5, z.size());
		
		check = sub.contains(11); //contains  
		assertEquals("contained?", false, check);
		check = sub.contains(7);
		assertEquals("contained?", true, check);
		
		
		sub.clear(); //clear 
		assertEquals("modified?", 40-10, z.size()); //initial size - initial sublist size
		
		sub = z.subList(0, 10);
		check = sub.containsAll(x);
		assertEquals("contained?", true, check);
		x.add(5);
		check = sub.containsAll(x);
		assertEquals("contained?", false, check);
		x.remove(5);
		
		check = sub.contains(7);
		assertEquals("contained?", false, check);
		check = z.contains(7);
		assertEquals("contained?", false, check);
		
		Object item = sub.get(9);
		assertEquals("got?", 4, item);
		
		try 
		{
			item = sub.get(10);
			
		}
		catch (Exception e )
		{
			//System.out.println(e);
			check = e instanceof IndexOutOfBoundsException;
			assertEquals("exception?", true, check);
		}
		
		
		
		
	}
	
	/**
	* <p>
	* <b>Test 18</b><br>
	* <b>Summary</b> <br>
	* In this test some methods are called on a sublist, especially iterators are used on a sublist of a sublist.<br>
	* </p> 
	* <b>Test Mehod Design</b><br>
	* This test is meant to check the subList() method, especially the behaviour of iterators on a sublist and the behaviour of sublist.subList().<br>
	* <b>Test Description</b><br>
	* Numbers from 0 to 49 are added to z. SubList sub is created from 40 (included) to 50 (excluded). A ListIterator is created, it then iterates forwards and backwards on the sublist, 
	* while iterating it checks if the elements in the view are those expected. A subList of sub, subsub, is created from 0 (included) to 5 (excluded).
	* An iterator iterates through subsub and deletes every element. An element (=67) is added by itself, 5 others (62 - 66) are added by an iterator.<br>
	* <b>Pre-Condition</b><br>
	* The z list is empty.<br>
	* <b>Post-Condition</b><br>
	* The z list contains numbers from 0 to 39, 62 to 67, 45 to 49. sub includes the 2nd and 3rd interval, subsub includes only the 2nd. <br>
	* <b>Expected Results</b><br>
	* Iterators are expected to work properly on sublists too (for example, adding elements where the previous element should be, indexes being consistent with their sublist).
	* Removal and insertion of elements and changes in size caused by them should propagate to the "middle list" and backing list and its vector. <br>
	*/
	@Test
	public void list_sublist_2()
	{
		int i;
		int j;
		boolean check;
		for (i =0; i<50; i++)
		{
			z.add(i);
		}
		assertEquals("size?", z.size(), 50);
		
		HList sub = z.subList(40, 50);
		HIterator it = sub.iterator();
		while (it.hasNext())
		{
			j = (int)it.next();
		}
		HListIterator iter = sub.listIterator();
		i=40;
		
		
		check = iter.hasNext();
		assertEquals("size?", true, check);
		while (iter.hasNext())
		{
			j = (int)iter.next();
			//System.out.println(j);
			assertEquals("iterated element?", i, j);
			i++;
		}
		
		while (iter.hasPrevious() )
		{
			j = (int)iter.previous();
			i--;
			//System.out.println(j);
			assertEquals("iterated element?", i, j);
		}
		
		
		HList subsub = sub.subList(0, 5);
		//System.out.println("before");
		iter = subsub.listIterator();
		i=40;
		while (iter.hasNext())
		{
			j = (int)iter.next();
			iter.remove();
			//System.out.println(j);
			assertEquals("iterated element?", i, j);
			i++;
		}
		
		//System.out.println("sizes");
		//System.out.println(z.size());
		//System.out.println(sub.size());
		//System.out.println(subsub.size());
		assertEquals("sizes?", 45, z.size());
		assertEquals("sizes?", 5, sub.size());
		assertEquals("sizes?", 0, subsub.size());
		
		subsub.add(67);
		
		//System.out.println();
		iter = subsub.listIterator();
		assertEquals("next?", true, iter.hasNext());
		assertEquals("next?", false, iter.hasPrevious());
		for (i=0; i<5; i++)
		{
			j = iter.nextIndex();
			iter.add(62+i);
			assertEquals("index change?", j+1, iter.nextIndex());
			assertEquals("inserted before?", 62+i, iter.previous());
			iter.next(); //back in place 
			assertEquals("unaffected next?", 67, iter.next());
			iter.previous(); //back in place
			
		}
		assertEquals("sublist size?", 6, subsub.size());
		assertEquals("sizes?", 11, sub.size());
		assertEquals("sizes?", 51, z.size());
		
		/*
		while (iter.hasPrevious())
		{
			iter.previous();
		}
		while (iter.hasNext())
		{
			System.out.println(iter.next());
		}
		*/
		//System.out.println(subsub.get(0));
		
		
		check = ( z.get(40)==sub.get(0) && sub.get(0)==subsub.get(0) && subsub.get(0).equals(62) );
		
		assertEquals("insert?", true, check);
		
	}
	
	
	
	/**
	* <p>
	* <b>Test 19</b><br>
	* <b>Summary</b> <br>
	* In this test some methods are called on a sublist, especially some methods implemented with iterators or that take collections as parameters.<br>
	* </p> 
	* <b>Test Mehod Design</b><br>
	* This test is meant to check the addAll, equals, hashCode, indexOf, retainAll, containsAll, removeAll, toArray methods in sublists. <br>
	* <b>Test Description</b><br>
	* Numbers from 0 to 19 are added to z. SubList sub ranges from 5 to 15, subsub from 0 to 5 (of sub). List x is made copying subsub.<br>
	* x is added to subsub (they are not equal now).
	* subsub is cleared. [0, "no", null] are inserted in subsub. x is overwritten, copying subsub. 0 is set to false in subsub. 
	* null is removed by subsub. ["maybe", 'y', 1] are added to subsub. Only elements in x are retained in subsub (only "no"). null and 0 are added to subsub, so x is contained in  it.
	* "no" is added to subsub, lastIndexOf("no") is called before and after removing the element at index 3, giving different results. All elements from x are removed from subsub, leaving it empty.
	* Numbers from 5 to 9 are added to subsub (this should bring z to having numbers from 0 to 19). subsub is copied in 2 Object[] (arr1, arr2) by toArray() and toArray(arr2). <br>
	* <b>Pre-Condition</b><br>
	* The z list is empty.<br>
	* <b>Post-Condition</b><br>
	* The z list contains numbers from 0 to 19. sub has a view over the 5-15 range, subsub over 5-10. arr1 and arr2 have copies of subsub, the rest of their contents are null. <br>
	* <b>Expected Results</b><br>
	* The sublists handle null elements, the sizes keep being consistent between sub and backing lists during the test. <br>
	* equals, hashCode, containsAll and other methods all behave as described by the documentation and as tested above.  <br>
	*/
	@Test
	public void list_sublist_3()
	{
		for (int i =0; i<20; i++)
		{
			z.add(i);
		}
		assertEquals("size?", z.size(), 20);
		
		HList sub = z.subList(5, 15);
		HList subsub = sub.subList(0,5);
		HListIterator iter = subsub.listIterator();
		assertEquals("size?", sub.size(), 10);
		assertEquals("size?", subsub.size(), 5);
		
		//System.out.println("subsub:"+subsub.size()+" sub:"+sub.size()+" z:"+z.size());
		HList x = new ListAdapter(subsub);
		subsub.addAll(x);
		//System.out.println("subsub:"+subsub.size()+" sub:"+sub.size()+" z:"+z.size());
		assertEquals("size z?", z.size(), 25);
		assertEquals("size sub?", sub.size(), 15);
		assertEquals("size subsub?", subsub.size(), 10);
		
		subsub.clear();
		assertEquals("size z?", z.size(), 15);
		assertEquals("size sub?", sub.size(), 5);
		assertEquals("size subsub?", subsub.size(), 0);
		assertEquals("empty?", true, subsub.isEmpty());
		
		subsub.add(0);
		subsub.add(null);
		subsub.add("no");
		boolean check = subsub.contains(null);
		assertEquals("found?", true, check);
		
		x = new ListAdapter(subsub);
		check = subsub.equals(x);
		assertEquals("equal?", true, check);
		assertEquals("equal hash?", subsub.hashCode(), x.hashCode());
		
		subsub.set(0, false);
		check = subsub.equals(x);
		assertEquals("equal?", false, check);
		
		assertEquals("index?", 1, subsub.indexOf(null));
		assertEquals("index?", 1, sub.indexOf(null));
		assertEquals("index?", 6, z.indexOf(null));
		
		subsub.remove(null); 
		assertEquals("size z?", z.size(), 17);
		assertEquals("size sub?", sub.size(), 7);
		assertEquals("size subsub?", subsub.size(), 2);
		
		subsub.add("maybe");
		subsub.add('y');
		subsub.add(1);
		subsub.retainAll(x);
		assertEquals("size z?", z.size(), 16);
		assertEquals("size sub?", sub.size(), 6);
		assertEquals("size subsub?", subsub.size(), 1);
		
		subsub.add(null);
		subsub.add(0);
		check = subsub.containsAll(x);
		assertEquals("contained?", true, check);
		
		assertEquals("got?", subsub.get(0), "no");
		subsub.add("no");
		assertEquals("index?", 3, subsub.lastIndexOf("no"));
		subsub.remove(3); 
		assertEquals("index?", 0, subsub.lastIndexOf("no"));
		
		subsub.removeAll(x);
		assertEquals("size z?", z.size(), 15);
		assertEquals("size sub?", sub.size(), 5);
		assertEquals("size subsub?", subsub.size(), 0);
		
		subsub.add(5);
		subsub.add(6);
		subsub.add(7);
		subsub.add(8);
		subsub.add(9);
		
		Object[] arr1 = new Object[20];
		Object[] arr2 = new Object[20];
		
		arr1 = subsub.toArray();
		arr2 = subsub.toArray(arr2);
		for (int i=0; i<subsub.size(); i++)
		{
			check = ( subsub.get(i)==arr1[i] && arr1[i]==arr2[i] );
			//System.out.println( "subl:"+subsub.get(i)+" arr1:"+arr1[i]+" arr2:"+arr2[i] );
			assertEquals("equal?", true, check);
		} 
		assertEquals("equal?", null, arr2[subsub.size()]);
		
		
		/*
		iter = z.listIterator();
		while (iter.hasNext())
		{
			System.out.println(iter.next());
		}
		*/
		
	}
	
	
}