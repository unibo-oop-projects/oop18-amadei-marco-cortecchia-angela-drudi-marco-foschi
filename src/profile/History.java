package profile;
/**
 * 
 * @author Angela Cortecchia
 *
 */
import java.io.IOException;

public interface History {

	void addMatch(PlayerImpl scores);
	
	void deleteHistory() throws ClassNotFoundException, IOException;
}
