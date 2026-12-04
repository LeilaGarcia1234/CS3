import java.util.Arrays;
import java.util.AbstractCollection;
import java.util.Iterator;
import java.util.Queue;
import java.util.NoSuchElementException;

public class CappedIntQueue extends AbstractCollection<Integer> implements Queue<Integer>
{
   private Integer[] myQueue;
   //num elements in queue
   int size = 0;
   
   // No-arg constructor should use a default size of 16.
   public CappedIntQueue() {
      myQueue = new Integer[16];
   }
   
   public CappedIntQueue(int size) {
      myQueue = new Integer[size];
   }
   
   // Returns the number of elements, not the capacity.
   public int size() {
      return size;
   }

   public boolean offer(Integer item) { 
      if(size+1 <= myQueue.length)
      { 
         size++;
         myQueue[size-1] = item;
         return true;
      }
      return false;
   }

   public Integer poll() {
      //remove element in spot 0 if size > 0 and then move all elements left one
      if(size <= 0)
         return null; 
      size--;
      Integer num = myQueue[0];
      
      for(int i=1; i<=size; i++){
         myQueue[i-1] = myQueue[i];
      }
      
      return num;
   }

   public Integer peek() {
      return myQueue[0];
   }
   
   // This should call offer() and throw an exception when offer returns false.
   public boolean add(Integer item) {
      if(offer(item))
         return true;
      throw new IllegalStateException("no");
   }

   // This should call poll() and throw an exception when offer returns null.
   public Integer remove() {
      
         return poll();
      //throw new NoSuchElementException("no");
   }

   // This should call peek() and throw an exception when offer returns null.
   public Integer element() {
      if(offer(peek()))
         return peek();
      throw new NoSuchElementException("no");
   }

   public boolean isEmpty() {
      if(size>0)
         return false;
      return true;
   }
   
   // Loop thru array and store null everywhere.
   public void clear() {
      for(int i=0; i<myQueue.length; i++)
      {
         myQueue[i] = null;
      }
   } 
   
   public String toString() {
      return Arrays.toString(myQueue);
   }
///////////////-----------
   public Iterator<Integer> iterator() 
   {
      Iterator<Integer> it = new IntQueueIterator();
      return it;
   }
    
   class IntQueueIterator implements Iterator<Integer> 
   {
      private int currentIndex = 0;
   
       // prevent creating a synthetic constructor
      IntQueueIterator() 
      {  
         currentIndex = 0;
      }
   
      @Override
      public boolean hasNext() {
      if(size != myQueue.length && myQueue[currentIndex+1] != null)
         return true;
      return false;
      }
   
      @Override
      public Integer next() {
         if(hasNext())
         {
            currentIndex++;
            return myQueue[currentIndex];
         }
         return 0;
      }
   
      @Override
      public void remove() {
         throw new UnsupportedOperationException("Remove operation is not supported.");
      }
   }
}