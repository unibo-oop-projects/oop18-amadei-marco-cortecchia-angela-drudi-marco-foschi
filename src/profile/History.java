package profile;

import java.io.IOException;

public interface History {

	void addMatch(PlayerImpl scores);
	
	void deleteHistory() throws ClassNotFoundException, IOException;
	
//	boolean createMyFile() throws IOException;
//	
//	void writeOnFile() throws IOException;
}
