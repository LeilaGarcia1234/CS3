//© A+ Computer Science  -  www.apluscompsci.com
//Name -
//Date -
//Class -
//Lab  -

//ArrayList of ints
//or
//array of ints

import java.util.ArrayList;
import static java.lang.System.*;

public class IntQueue
{
	//pick your storage for the queue
	//you can use the an array or an ArrayList

	//option 1
	private int[] rayOfInts;
	private int numInts;

	//option 2
	private ArrayList<Integer> listOfInts;

	public IntQueue()
	{
      listOfInts = new ArrayList<>();
      rayOfInts = new int[numInts];
	}

	public void add(int item)
	{
      if(rayOfInts[0] == null)
         rayOfInts[0] = item;
      else
         throw new IllegalStateException("no");
	}

	public int remove()
	{
		if(rayOfInts.length != 0)
         rayOfInts[0] = null;
         
      return rayOfInts[0];
	}

	public boolean isEmpty()
	{
		for(int i=0; i<rayOfInts.length; i++)
      {
         if(rayOfInts[i] != null)
            return false;
      }
      
      return true;
	}

	public int peek()
	{
		return 0;
	}

	public String toString()
	{
		return "";
	}
}
