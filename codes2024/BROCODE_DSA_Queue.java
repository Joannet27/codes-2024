import java.util.LinkedList;
import java.util.Queue;


public class BROCODE_DSA_Queue
{
   public static void main(String[] args)
   {
    /* 
      Queue = FIFO data structure (First-In First out)
              A collection designed for holding elements prior to Linear data stucture
              Ex: a checkout line
      /enqueue = adding object to the end of the queue
         add = enqueu, offer();
      /dequeue = removing object from the head of the queue
         remove =  dequeue, poll();
   */
   
   /*
       where can quese be useful?
       
       1. keyboard buffer(letter should appear on the screen in the order they're pressed
       2.printer quese(print jobs should be completed in order)
       3. used in LinkedList, PriorityQuese, Breadth-first search
   */
   
      Queue<String> queue = new LinkedList<String>(); //Queue<String> would not instantiate the type because Queue is a interface
      
      System.out.println(queue.isEmpty());//check if queue empty before enqueuing
      
      queue.offer("Karen");
      queue.offer("Chad");
      queue.offer("Steve");   //.offer() add the item at the end of the line
      queue.offer("Harold");
      
      System.out.println(queue.isEmpty());//check if queue empty after enqueuing
      
      System.out.println("Queue after enqueing");
      System.out.println(queue);
      System.out.println("size of the queue: "+queue.size());//print the size the queue
      System.out.println();
   
      System.out.println(queue.peek());//look and return the item with out remove it from the queue
      
      System.out.println("Queue with peek");
      System.out.println(queue);
      System.out.println("Chad in line? "+queue.contains("Chad"));//ask/check if item is in the queue but not where 
      System.out.println();
      
      queue.poll();// used to remove the first item in the queue
      queue.poll();
      queue.poll();
      System.out.println("Queue after dequeue");
      System.out.println(queue);
   
   }
}