// doubly class   
//self note look in lab 6.16  head and tail prob isnt need but in demo test that later

public class Playlist extends Song
{
   private Song head;
   private Song tail;
   private int size; // Number of Songs
   
   private Song current;

   /* 
      constructor
   */
   public Playlist() 
   {
      size = 0;
      head = null;
      tail = null;
   }
   /*
      add Song method
      @param addToEnd get the song that is going to be add at the end of list
   */
   public void add(Song addToEnd) 
   {
   
      if (head == null) 
      {
         head = addToEnd;
         tail = addToEnd;
      } 
      else 
      {
         tail.setNext(addToEnd);
         addToEnd.setPrev(tail);
         tail = addToEnd;
      }
   }
   /* 
      insertAfter method
      @param newSong get the new song that will be add after current playing
      @param currSong get the current playing song 
   */
   public void insertAfter(Song newSong,Song currSong)//need two paramerter 
   {
      if (currSong == null) {
      // Insert at the beginning of the playlist
         currSong.setNext(currSong);
         if (head != null) {
            head.setPrev(newSong);
         }
         head = newSong;
         if (tail == null) {
            tail = newSong;
         }
      } else {
         Song nextSong = currSong.getNext();
         newSong.setNext(nextSong);
         newSong.setPrev(currSong);
         currSong.setNext(newSong);
         if (nextSong != null) {
            nextSong.setPrev(newSong); // Update the previous reference of the next song
         } else {
            tail = newSong;
         }
      }
   }

   /*
      remove Song
      @param curSong get the current playing song to remove from the list 
   */ 
   public void removeSong(Song curSong) {   
      Song nexSong = head.getNext();
      Song preSong = tail.getPrev();
    
      if (nexSong != null) {
         nexSong.setPrev(preSong);
      }
      else
      {
         tail = preSong;
      }
    
      if (preSong != null) {
         preSong.setNext(nexSong);
      }
      else 
      {
         head = nexSong;
      }
   }
  
  // methods to get current, next, previous songs
  /*
      set the current song that playing
      @param currSong take in the current song that is playing right now
  */
   public void setCurrent(Song currSong)
   {
      current = currSong;
   }
     
   /* 
      get the infomation of the current song
      @return return the current song 
   */
   public Song getCurrent()
   {
      return current;
   } 
   
   /*
      get the next song 
      @return return the next song on the list
   */
   public Song getNextSong() //get the next song after current song
   {
      if (head != null) 
      {
         return head.getNext();  
      } 
      else 
      {
         return null; 
      }
   }
   
   /*
      get previous song
      @return return to the previous song on the list
   */      
   public Song getPreviousSong() //get the previous song before current song
   {
      if (current != null) 
      {
         return tail.getPrev();
      }
      else 
      {
         return null; 
      }
   }
   
   
    /*
      toString to print out the content of the playlist
    */  
   @Override
   public String toString() {
      String playlistInfo = "";
   
      Song currentSong = head;
   
      while (currentSong != null) {
         playlistInfo += "Name: " + currentSong.getName() + 
                         " Artist: " + currentSong.getArtist() +
                         " Album: " + currentSong.getAlbum() + 
                         " Length: " + currentSong.getLength() + "\n";
      
         currentSong = currentSong.getNext();
      }
   
      return playlistInfo;
   }
}