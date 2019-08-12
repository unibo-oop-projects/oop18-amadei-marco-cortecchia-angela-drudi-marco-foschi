package profile;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

import player.UserImpl;
import settings.GlobalSettings;
import settings.GlobalSettingsImpl;
import profile.Player;
import profile.PlayerImpl;

public class HistoryImpl implements History {

	
	//implementa o estende classe serializable
	
	//SALVARE DATI UTENTE SU FILE E POI TROVARE UN MODO DI CARICARLI RICREANDO UN "PROFILO UTENTE"
	
	//TODO LISTA DI OGGETTI, I CUI OGGETTI SONO FILE CON LE INFO DEL GIOCO FINITO 
	
	
	static String path = "C:/History.txt";
	private int maxRead = 5000;
	
	
	public HistoryImpl() {
		try {
			createMyFile();
		} catch (IOException e) {
			e.printStackTrace();
		}	
	}
	
	//TODO EVENTUALLY REMOVE SYSOUT S METHODS IN THE TRY-CATCH
	
	public boolean createMyFile() throws IOException {
		File file = new File(path);
		if(file.exists() || file.createNewFile()) {
			FileWriter fw = new FileWriter(path);
			return true;
		}
		else {
			System.out.println("An error occurred creating file " + path);
			return false;
		}
	}
	
	public void writeOnFile() throws IOException{
		if(createMyFile()) {
			try {
				File file = new File(path);
				FileWriter fw = new FileWriter(file);
				fw.write("-Player: " + UserImpl.username + "\n\t-Points: " + PlayerImpl.points + "\n\t-Number of moves: " 
						+ PlayerImpl.nMoves + "\n\t-Difficulty: " + PlayerImpl.diff + "\n\t-Victory: " + PlayerImpl.victory + "\n\n\n");
				//TODO in fw.write mancano i dati riguardanti a giorno, orario e durata partita
				fw.flush();
				fw.close();
			} catch(IOException e){
				e.printStackTrace();
			}
		}else {
			System.out.println("An error occurred.");
		}
	}	
}

//TODO METODO PER CANCELLARE STORICO


//objectoutputstream 
//