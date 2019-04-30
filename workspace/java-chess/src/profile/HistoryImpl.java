package profile;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class HistoryImpl implements History {

	//SALVARE DATI UTENTE SU FILE E POI TROVARE UN MODO DI CARICARLI RICREANDO UN "PROFILO UTENTE"
	
	//TODO LISTA DI OGGETTI, I CUI OGGETTI SONO FILE CON LE INFO DEL GIOCO FINITO 
	
	
	String path;
	
	
	public HistoryImpl(String a) {
		this.path = a;
		try {
			createMyFile();
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
	

	
	//TODO EVENTUALLY REMOVE SYSOUT S METHODS IN THE TRY-CATCH
	
	
	
	@Override
	public void saveResult(String user) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public void showResults() {
		// TODO Auto-generated method stub
		
	}
	
	
	private boolean createMyFile() throws IOException {
		File file = new File(path);
		if(file.exists() || file.createNewFile()) {
			return true;
		}
		else {
			System.out.println("An error occurred creating file " + path + "for saving results.");
			return false;
		}
	}
	
	public boolean writeOnFile() {
		
		
		return false;
	}
	
}
