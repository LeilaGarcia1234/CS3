import java.util.Deque;
import java.util.Queue;
import java.util.Stack;
import java.util.LinkedList;

public class PalinList {
   // Use a queue and stack to determine whether the string
   // represents a palindrome.
   public static boolean isPalin(String list) {
      //make stack
      Stack<String> stack = new Stack<>();
      String[] words = list.split(" ");
      for(String word : words)
      {
         stack.push(word);
      }
      //make queue
      Queue<String> queue = new LinkedList<>();
      for(String word : words)
      {
         queue.offer(word);
      }
      //compare
      
      
      while(!queue.isEmpty())
      {
         if(!stack.pop().equals(queue.poll()))
            return false;
      }
      return true;
   }
   
   /* Once you've implemented isPalin using a stack and queue,
    * try to do so using just a stack. Then try using a deque.
    */
}