import java.util.Scanner;
 /*
   This is a demo class for 
   Project-1: PlaylistTest
*/


public class DemoTest
{
   public static void main(String[] args)
   {
      Scanner scnr = new Scanner(System.in);
            
      String songName = "";
      String artist = "";
      String album = "";
      int length = 0;
      
      String menuOption = "";// take menue option  in string
   
   
      PlaylistTest playlist =  new PlaylistTest();
      Songtest currentSong = playlist.getCurrent();
      
      do
      {
         System.out.println("menu option\n"+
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
            playlist.add(songName, artist,album,length);
            Songtest newSong = new Songtest(songName, artist,album,length);
            currentSong = newSong;
            
            
         }
         if(menuOption.equals("2"))
         {
            playlist.setCurrent(playlist);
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
                       
            Songtest newSong = new Songtest(songName, artist,album,length);
            //insert after current
            playlist.insertAfter(newSong,currentSong);
            currentSong = newSong;
            
         }
         if(menuOption.equals("3"))//display playlist
         {
            System.out.println(playlist.toString());
         }
         if(menuOption.equals("4"))
         {
            if(currentSong != null)
            {
               System.out.println(currentSong.getName() + " by " + currentSong.getArtist() );
            }
            else
            {
               System.out.println("Error");
            }
         }
         System.out.println();
      }while(!menuOption.equalsIgnoreCase("E"));
      
      System.out.println(currentSong);
      System.out.print(playlist);            
   }//main bracket
}//class bracket

/* Objective
   add song to playlist 
   insert new song after current song
      - if add in empty playlist, the song will be current
   
   Display playlist content
   Display current song
      first song should be display
         (creat song reference vairable and assign first song)
   Remove current song
   Skip to next song
   Return previous song
   Exit
*/

/* menu option
          "1) add song
           2) insert new song
           3) print contents
           4) display current song
           5) remove current song
           6) skip/next song
           7) back/previous song"   
        */  

/*
       //if 1  
        list.add();
       // if 2
        list.insert(); 
       // if 3
        toString playlist
       // if 4
        Songtest.getName
            .getArtist
            .getAlbum
            .getlength
       // if 5
        list.remove();
       // if 6
        Songtest.getNext();
       // if 7  
        Songtest.getPrev();
*/