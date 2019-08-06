package profile;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import player.PlayerColor;
import settings.GlobalSettings;
import settings.GlobalSettingsImpl;
import profile.Player;

public class HistoryImpl implements History {

	//SALVARE DATI UTENTE SU FILE E POI TROVARE UN MODO DI CARICARLI RICREANDO UN "PROFILO UTENTE"
	
	//TODO LISTA DI OGGETTI, I CUI OGGETTI SONO FILE CON LE INFO DEL GIOCO FINITO 
	
	
	static String path = "C:/History.txt";
	
	
	public HistoryImpl() {
		try {
			createMyFile();
		} catch (IOException e) {
			e.printStackTrace();
		}	
	}
	
	//TODO EVENTUALLY REMOVE SYSOUT S METHODS IN THE TRY-CATCH
	
	
	public void saveResult(String user) {
		// TODO Auto-generated method stub
		
	}
	
	public void showResults() {
		// TODO Auto-generated method stub	
	}
	
	public static boolean createMyFile() throws IOException {
		File file = new File(path);
		if(file.exists() || file.createNewFile()) {
			return true;
		}
		else {
			System.out.println("An error occurred creating file " + path + "for saving results.");
			return false;
		}
	}
	
	public static void writeOnFile() throws IOException{
		if(createMyFile()) {
			try {
				File file = new File(path);
				FileWriter fw = new FileWriter(file);
				fw.write("Player: " + player.UserImpl.username + );
			}
		}
		
	}
	
}
