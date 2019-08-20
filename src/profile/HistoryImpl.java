package profile;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import profile.PlayerImpl;

public class HistoryImpl implements History, Serializable {

	private static final long serialVersionUID = 1L;
	public List<PlayerImpl> matches = new ArrayList<>();
	
	public void addMatch(PlayerImpl scores) { //TODO dovrei prendere solo le vittorie nella ranking
		matches.add(scores); 
	}

	public void serialize() throws IOException {
		FileOutputStream fos = new FileOutputStream("History");
		ObjectOutputStream oos = new ObjectOutputStream(fos);
		oos.writeObject(this);
		oos.close();
		fos.close();
	}
	
	public static HistoryImpl deserialize() throws ClassNotFoundException, IOException {
		try
		{
			FileInputStream fis = new FileInputStream("History2");
			ObjectInputStream ois = new ObjectInputStream(fis);
			HistoryImpl history = (HistoryImpl) ois.readObject();
			fis.close();
			ois.close();
			return history;
		}
		catch(IOException e)
		{
			System.out.println("No file saved found!");
		}
		return new HistoryImpl();
	}
	
	public void deleteHistory() throws ClassNotFoundException, IOException {
		this.matches.clear();
		this.serialize();
	}
}