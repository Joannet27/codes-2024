// doubly class   
//self note look in lab 6.16  head and tail prob isnt need but in demo test that later

public class PlaylistTest extends Songtest
{
   private Songtest head;
   private Songtest tail;
   private int size; // Number of songs
   private Songtest current;

   public PlaylistTest() 
   {
      size = 0;
      head = null;
      tail = null;
   }
   /*
      add song method
   */
   public void add(String songName, String artist, String album, int length) 
   {
      Songtest newSongtest = new Songtest(songName, artist, album, length);
   
      if (head == null) 
      {
         head = newSongtest;
         tail = newSongtest;
      } 
      else 
      {
         tail.setNext(newSongtest);
         newSongtest.setPrev(tail);
         tail = newSongtest;
      }
      size++;
   }
   /* 
   insertAfter method
   */
   public void insertAfter(Songtest newSong,Songtest currSong)//need two paramerter 
   {
      
      if(currSong == null)
      {
         head = newSong;
         tail = head;
      }
      else if (currSong == tail)
      {
         tail.setNext(newSong);
         newSong.setPrev(tail);
         tail = newSong;    
      }
      else 
      {
         if(currSong != null && currSong.getNext() != null)
         {
            Songtest temp = currSong.getNext();
            newSong.setNext(temp);
            newSong.setPrev(currSong);
            currSong.setNext(newSong);
            temp.setPrev(newSong);
         }
         else
         {
            System.out.print("ERROR");
         }
      }
      size++;
   }

   /*
   remove song
   */ 
   public void removeSong(Songtest curSong)
   {   
      Songtest nexSong = curSong.getNext();
      Songtest preSong = curSong.getPrev();
      if (nexSong != null)
      {
         nexSong.setPrev(preSong);
      }
      else
      {
         tail = preSong;
      }
      if (preSong != null)
      {
         preSong.setNext(preSong);
      }
      else
      {
         head = nexSong;
      }
      size--;
   }
   
   public void setCurrent(Songtest currSong)
   {
      current = currSong;
   }    
   
   public Songtest getCurrent()
   {
      return current;
   } 
        

   @Override
   public String toString() {
      String playlistInfo = "";
   
      Songtest currentSongtest = head;
   
      while (currentSongtest != null) {
         playlistInfo += "Name: " + currentSongtest.getName() + 
                         " Artist: " + currentSongtest.getArtist() +
                         " Album: " + currentSongtest.getAlbum() + 
                         " Length: " + currentSongtest.getLength() + "\n";
      
         currentSongtest = currentSongtest.getNext();
      }
   
      return playlistInfo;
   }
}