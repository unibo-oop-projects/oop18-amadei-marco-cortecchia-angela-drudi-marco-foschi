package player;
/**
 * 
 * @author Angela Cortecchia
 *
 */
import settings.MatchSettings;

public interface User {

	String getUser();
	
	MatchSettings.Difficulty getDifficulty();
	
	enum ColorPlayer{
		WHITE,
		BLACK;
	}
	
	ColorPlayer getColor();
}
