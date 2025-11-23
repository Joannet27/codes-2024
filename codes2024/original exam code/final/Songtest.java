// node(heart) class
public class Songtest
{
   private String name;
   private String artist;
   private String album;
   private int length;  
   private Songtest next;//next 'song' reference 
   private Songtest prev;//previous 'song' 
   
   //no-arg contructor
   public Songtest()
   {
      name = "";
      artist = "";
      album = "";
      length = 0;
   }
   
   //arg contructor
   public Songtest(String name, String artist, String album, int length)
   {
      this.name = name;
      this.artist = artist;
      this.album = album;
      this.length = length;
      this.next = null;
      this.prev = null;
   }
   // setter
   public void setName(String name)
   {
      this.name = name;
   }
   public void setArtist(String artist)
   {
      this.artist = artist;
   }
   public void setAlbum(String album)
   {
      this.album = album;
   }
   
   public void setLength(int length)
   {
      this.length = length;
   }
   
   public void setNext(Songtest next)
   {
      this.next = next;
   }
   
   public void setPrev(Songtest prev)
   {
      this.prev = prev;
   }
   
   // getter
   public String getName()
   {
      return name;
   }
   public String getArtist()
   {
      return artist;
   }
   public String getAlbum()
   {
      return album;
   }
   public int getLength()
   {
      return length;
   } 
   
   public Songtest getNext()
   {
      return next;
   }
   public Songtest getPrev()
   {
      return prev;
   }      
   
}