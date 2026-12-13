package myTest;

import java.util.*;
import org.junit.runner.notification.Failure;
import org.junit.runner.*;

/**
* TestRunner is the class that executes the tests contained in TestAdapter.
* 
* Please see the {@link TestAdapter} class for the test case. 
* @author Francesco Barban 
* 
*/
public class TestRunner
{
	//
	
	/**
	* <p> 
	* main method of TestRunner, runs JUnit tests.
	* </p>
	* @param args this class doesn't make use of the String[] args.
	*/
	public static void main(String[] args)
	{
		org.junit.runner.Result res = org.junit.runner.JUnitCore.runClasses(TestAdapter.class);
		// non ci sono informazioni utili da ottenere cosi'
		//System.out.println(res);
		System.out.println("Ho eseguito " + res.getRunCount() + " test");
		System.out.println("Ho eseguito i test in " + res.getRunTime() + " millisecondi");
		System.out.println("Sono falliti " + res.getFailureCount() + " test");
		List<Failure> l = res.getFailures();
		ListIterator<Failure> li = l.listIterator();
		while(li.hasNext())
		{
			System.out.println(li.next());
		}
	}
	
	/**
	* <p> 
	* Not meant to be used.
	* </p>
	*/
	public TestRunner()
	{
		//empty
	}
	
}