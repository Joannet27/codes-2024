import java.util.Stack;

public class BROCODE_DSA_Stacks
{
   public static void main(String[] args)
   
     // stack = LIFO data stucture (Last-In First-Out)
     //         stores objects into a sort of "vertical tower"
   
   /*
      uses of stacks
      1. undo/redo features in text editors
      2. moving back/ forward through browser history
      3. backtracking algorithms(maze, file directories)
      4. calling functions(call stacks)
   */
   
   {
      Stack<String> stack =  new Stack<String>();
      
      //.push method stacks/add items on top of other items
      stack.push("Minecraft");
      stack.push("Skyrim");
      stack.push("DOOM");
      stack.push("Borederlands");
      stack.push("FFVII");
      
      // check if stack list is empty
      System.out.println(stack.empty());
      
      //.pop method remove the item on the top of the stack list 
      String myFavGame = stack.pop();
      
      // print the stack list out
      System.out.println(stack);
      System.out.println(myFavGame);
      System.out.println(stack.peek());
      System.out.println(stack.search("Minecraft"));
      System.out.println(stack.search("Fallout76")); // will outout -1 because "Fallout76" doesnt exist 
   }
   
}
