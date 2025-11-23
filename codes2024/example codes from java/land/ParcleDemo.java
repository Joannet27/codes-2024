import java.io.*;
import java.util.Scanner;
import java.util.ArrayList;
/**
   The main class that display and run the object codes
*/
public class ParcleDemo
{
   public static void main(String[]arg)
   {
      Scanner keyboard = new Scanner(System.in);
     // variables
      int id;
      double landSize;
      String zoneType;
     
      String address;
      int buildSize;
     
      String replay = "yes";
      char again;
      
      ArrayList<ParcleLand2> parcleLand = new ArrayList<ParcleLand2>(); // array list
      
      do
      {
      // asking user for input
         System.out.print("Enter Parcle ID: ");
         id = keyboard.nextInt();
         System.out.print("Enter Land Size in Acre: ");
         landSize = keyboard.nextDouble();
         keyboard.nextLine();//buffer
         System.out.print("Enter Zoning Type: ");
         zoneType = keyboard.nextLine();
      
         System.out.print("Enter Street Address: ");
         address = keyboard.nextLine();
         System.out.print("Enter Building Size in Square Feet: ");
         buildSize = keyboard.nextInt();
      
         keyboard.nextLine();//buffer
         System.out.print("Loop again? ");// ask user to go again
         replay = keyboard.nextLine();
         again = replay.charAt(0);
         
         Building2 building = new Building2 (address, buildSize);
         ParcleLand2 land = new ParcleLand2(id, landSize, zoneType,building);
      
      
         System.out.println();
      //display
         System.out.println(building.toString());
         System.out.println(land.toString());
         System.out.printf("The Propery Tax is: $%.2f \n",land.getPropTax());
      
      }while (again == 'Y' || again == 'y'); //if the user answer first charater is y then loop again
     
      
     
     
   }
}

/* do while loop
   String again = "yes";
   do
      statement
      ex:Statement
         System.out.print("Asking user go again?")
         again = keyboard.nextLine();
   while( again.equalsIgnorCase("YES"));
   
*/
// key> keyboard.nextLine();//buffer
// example for calling double in 2 or less decimal place >System.out.printf("display message: %.2f \n",TempClass.getvariable());
