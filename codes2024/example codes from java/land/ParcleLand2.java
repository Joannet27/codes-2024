/**
   Class program
*/
public class ParcleLand2
{
   //private field
   private int parcleId;
   private double acreSize;
   private String zoning;
   private Building2 build; // aggregation 

   // non-arg constructor
   /**
   <discription> set the default value to the feilds   
   */
   public ParcleLand2()
   {
      parcleId = 0;
      acreSize = 0.0;
      zoning = "";
   }
   // arg constructor
   /**
      <discription>
      @param value
   */
   public ParcleLand2(int id, double acre, String type, Building2 data)
   {
      //assign param to field
      parcleId = id;
      acreSize = acre;
      zoning = type;
      build = new Building2(data);// aggregation deep copy
   }
   // methods
   //Setter
   /**
      @param
      @return
   */
   public void setId(int id)
   {
      parcleId = id;
   }
   public void setAsize(double acre)
   {
      acreSize = acre;
   }
   public void setZoning(String type)
   {
      zoning = type;
   }
   //Getter
   public int getId()
   {
      return parcleId;
   }
   public double getAsize()
   {
      return acreSize;
   }
   public String getZoning()
   {
      return zoning;
   }
   // getter #2
   public double getPropTax()
   {
      double taxCost = 0.0;
      double additional = 0.0;
      // Constant
      final int RESIDENT_BASE_TAX = 500;
      final int COMMERCIAL_BASE_TAX = 2000;
      final double COMMERCIAL_SIZE_LESS = 1.0;
      final double COMMERCIAL_SIZE_GREATER = 1.5;
      final double RESIDENT_SIZE_LESS = 0.5;
      final double RESIDENT_SIZE_GREATER = 0.75;
      final int COMMERCIAL_BASE_SIZE = 4000;
      final int RESIDENT_BASE_SIZE = 2000;
      // if
      if (zoning.equalsIgnoreCase("commercial"))
      {
         taxCost = COMMERCIAL_BASE_TAX;
         if(build.getBsize() < COMMERCIAL_BASE_SIZE)
         {
            additional = COMMERCIAL_SIZE_LESS;
         }
         if(build.getBsize() >= COMMERCIAL_BASE_SIZE)
         {
            additional = COMMERCIAL_SIZE_GREATER;
         }
      }else if(zoning.equalsIgnoreCase("residential"))
      {
         taxCost = RESIDENT_BASE_TAX;
         if(build.getBsize() < RESIDENT_BASE_SIZE)
         {
            additional = RESIDENT_SIZE_LESS;
         }
         if(build.getBsize() >= RESIDENT_BASE_SIZE)
         {
            additional = RESIDENT_SIZE_GREATER;
         }
      }
      return (taxCost * acreSize)+(additional*build.getBsize());
   }
   
   //Others Methods
   public String toString()
   {
      return "ParcleID: " + parcleId + "\n" +
             "Land Size(Acre): " + acreSize + "\n" +
             "Zoning Type :" + zoning + "\n";
   }


}// class body