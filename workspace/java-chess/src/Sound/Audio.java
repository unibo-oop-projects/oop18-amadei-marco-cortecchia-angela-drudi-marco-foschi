package Sound;

import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.applet.Applet;
import java.net.URL;

public class Audio  {

	private double volum;
	String path;
	private MediaPlayer media;
	
	public Audio(double volum,String path) {
		this.volum=volum;
		this.path=path;
		
	}
	
	//per far partire il suono di un tasto
	//es movimento pedina o clic di un bottone
	public void playSound() {
		new AudioClip(path).play(volum);
	}
	
	//fa partire la musica 
	public void musicPlay() {
		media=new MediaPlayer(new Media(path));
		media.setCycleCount(media.INDEFINITE);// ho scelto io, ma si piò cambiare, la mette all'infinito.
		media.setVolume(volum);
		media.play();
		
	}
	//stoppa la musica
	public void musicStop() {
		media.stop();
	}
	
	
	
}