/**
   aggeragation class
   Need the copy constructor
*/
public class Building2
{
   // Private Varables 
   private String streetAddress;
   private int buildingSize;

   /**
      no-arg constructor
   **/
   public Building2()
   {
      streetAddress = "";
      buildingSize = 0;
   }
   /**
      arg constructor
   **/
   public Building2(String address, int size )
   {
      streetAddress = address;
      buildingSize = size;
   }
   
   /**
      copy constructor
   **/
   public Building2(Building2 obj2)
   {
      streetAddress = obj2.streetAddress;
      buildingSize = obj2.buildingSize;
   }
   // Methods
         // setter methods
   public void setAddress(String a)
   {
      streetAddress = a;
   } 
   public void setBsize(int b)
   {
      buildingSize = b;
   }
         // getter methods
   public int getBsize()
   {
      return buildingSize;
   }
   
   //Other methods
   public String toString()
   {
      return "Street name: "+ streetAddress + "\nBuilding size in square ft: " + buildingSize;
   }
}// body bracket