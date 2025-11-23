import java.util.Scanner;
 /*
   Joanne Tran
   March/4/2024
   Project-1: Playlist
   
   Purpose of this project is to crate a song playlist 
   and maniulate around the playlist with a menu opion
*/


public class Demo
{
   public static void main(String[] args)
   {
      Scanner scnr = new Scanner(System.in);
              
      String songName = "";
      String artist = "";
      String album = "";
      int length = 0;
      
      String menuOption = "";// take menue option  in string
   
      Playlist playlist =  new Playlist();
      Song newSong;
      
      Song currentSong = playlist.getCurrent();
           
      do
      {
         System.out.println("Please select your option by entering the number shown on the menu option. ");
         System.out.println("Menu Option\n"+
                            "1) Add song\n"+
                            "2) Insert new song\n"+
                            "3) Display Playlist\n"+
                            "4) Display current song\n"+
                            "5) Remove current song\n"+
                            "6) Skip to next song\n"+
                            "7) Back to previous song\n"+
                            "E) Exit\n");
         menuOption = scnr.nextLine();
         
         if(menuOption.equals("1"))
         {
            System.out.print("Enter song name: ");
            songName = scnr.nextLine();
            System.out.print("Enter Artist name: ");
            artist = scnr.nextLine();
            System.out.print("Enter Album name: ");
            album = scnr.nextLine();
            System.out.print("Enter the length of the song in seconds: ");
            length = scnr.nextInt();
            scnr.nextLine();//clear buffer
            
            newSong = new Song(songName, artist,album,length);      
            if(currentSong == null)
            {
               currentSong = newSong;
            }
            playlist.add(newSong);
            
         }
         if(menuOption.equals("2"))
         {
            //get new song info
            System.out.print("Enter song name: ");
            songName = scnr.nextLine();
            System.out.print("Enter Artist name: ");
            artist = scnr.nextLine();
            System.out.print("Enter Album name: ");
            album = scnr.nextLine();
            System.out.print("Enter the length of the song in seconds: ");
            length = scnr.nextInt();
            scnr.nextLine();//clear buffer
                       
            newSong = new Song(songName, artist,album,length);
            if(currentSong == null)
            {
               currentSong = newSong;
            }
            playlist.insertAfter(newSong,currentSong);
         }
         if(menuOption.equals("3"))
         {
            System.out.print("Display Playlist:\n" + playlist.toString());
         }
         if(menuOption.equals("4"))
         {
            if(currentSong != null)
            {
               System.out.println(currentSong.getName() + " by " + currentSong.getArtist() );
            }
            else
            {
               System.out.println("No song currently playing");
            }
         
         }
         
         if(menuOption.equals("5"))//remove current song
         {
            System.out.println(currentSong.getName() + " is now removed.");
            playlist.removeSong(currentSong);
            
            Song nextPlaying = playlist.getNextSong();
            if(nextPlaying  != null)
            {
               playlist.setCurrent(nextPlaying);
               currentSong = playlist.getCurrent();
               System.out.println("Now playing: " + currentSong.getName());
            }
            else if(nextPlaying != null)
            {
               nextPlaying = playlist.getPreviousSong();
               playlist.setCurrent(nextPlaying);
               currentSong = playlist.getCurrent();
               System.out.println("Now playing: " + currentSong.getName());
            }
            else 
            {
               System.out.println("No more song in this playlist.");
            }
            
         }
         if(menuOption.equals("6"))
         {
            Song nextSong = currentSong.getNext();
            
            if(nextSong != null)
            {     
               playlist.setCurrent(nextSong);
               currentSong = playlist.getCurrent();
               System.out.println("now playing: " + currentSong.getName());
            }
            else
            {
               System.out.print("No next song available.");
            }
         }
         if(menuOption.equals("7"))
         {
            Song previousSong = playlist.getPreviousSong();
            
            if(previousSong != null)
            {     
               playlist.setCurrent(previousSong);
               currentSong = playlist.getCurrent();
               System.out.println("now playing: " + currentSong.getName());
            }
            else
            {
               System.out.print("No previous song available.");
            }
            
         }
         
         System.out.println();
      }while(!menuOption.equalsIgnoreCase("E"));
      
                 
   }//main bracket
}//class bracket
