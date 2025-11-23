// node(heart) class
public class Song
{
   private String name;
   private String artist;
   private String album;
   private int length;
   
   
   private Song next;//next 'song' reference 
   private Song prev;//previous 'song' 
   
   //no-arg contructor
   public Song()
   {
      name = "";
      artist = "";
      album = "";
      length = 0;
   }
   
   //arg contructor
   /*
      @param name get the song name 
      @param artist get the artist name 
      @param album get the album name 
      @param length get the song length in seconds
   */
   public Song(String name, String artist, String album, int length)
   {
      this.name = name;
      this.artist = artist;
      this.album = album;
      this.length = length;
   }
   // setter
   /*
      Set the song name
      @param name get the entered song name to set in variable
   */
   public void setName(String name)
   {
      this.name = name;
   }
   /*
      Set artist name
      @param artist get the entered artist name to set in variable
   */
   public void setArtist(String artist)
   {
      this.artist = artist;
   }
   /*
      Set album name
      @param album get the entered album name to set in vaiable
   */
   public void setAlbum(String album)
   {
      this.album = album;
   }
   /*
      Set length of the song
      @param length get the entered length to set in variable 
   */
   public void setLength(int length)
   {
      this.length = length;
   }
   /*
      Set the previous node
      @param next get the song to set as next node
   */
   public void setNext(Song next)
   {
      this.next = next;
   }
   /*
      Set the previous node
      @param prev get the song to set as previous node
   */
   public void setPrev(Song prev)
   {
      this.prev = prev;
   }
   
   // Getter
   /*
      Get the song name
      @return return the song name
   */
   public String getName()
   {
      return name;
   }
   /*
      Get the artist name
      @return return the artist name of the song
   */
   public String getArtist()
   {
      return artist;
   }
   /*
      Get album name
      @return return the album name of the song
   */
   public String getAlbum()
   {
      return album;
   }
   /*
      Get length of the song in seconds
      @return return length of the song in seconds

   */
   public int getLength()
   {
      return length;
   } 
   /*
      Get the next node 
      @return return the next node
   */
   public Song getNext()
   {
      return next;
   }
   /*
      Get the previous node
      @return return the previous node
   */
   public Song getPrev()
   {
      return prev;
   }
 
}