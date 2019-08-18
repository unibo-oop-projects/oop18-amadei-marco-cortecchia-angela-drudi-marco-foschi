package Sound;
import java.io.File; 
import java.io.IOException; 
import java.util.Scanner; 
  
import javax.sound.sampled.AudioInputStream; 
import javax.sound.sampled.AudioSystem; 
import javax.sound.sampled.Clip; 
import javax.sound.sampled.LineUnavailableException; 
import javax.sound.sampled.UnsupportedAudioFileException; 



public class Audio  {

	
	String path;
	
	Clip clip; 
    
    // current status of clip 
    String status;       
    AudioInputStream audioInputStream; 

	
	public Audio(String path) throws UnsupportedAudioFileException, IOException, LineUnavailableException 
	{
		
		this.path=path;
		
		//create an AudioStream
		audioInputStream = AudioSystem.getAudioInputStream(new File(path).getAbsoluteFile());
		// create clip reference 
        clip = AudioSystem.getClip();          
        // open audioInputStream to the clip 
        clip.open(audioInputStream);           
        clip.loop(Clip.LOOP_CONTINUOUSLY);
	}
	
	
	 // Method to play the audio 
    public void play()  
    { 
        //start the clip 
        clip.start(); 
          
        status = "play"; 
    } 
	
    public void stop() throws UnsupportedAudioFileException,IOException, LineUnavailableException  
    { 
        
        clip.stop(); 
        clip.close(); 
    } 
    
    
	
}