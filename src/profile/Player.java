package profile;

/**
 * 
 * @author Angela Cortecchia
 *
 */
import java.util.*;
import settings.MatchSettings.Difficulty;;

public interface Player {
	
	Difficulty getDiff();
	
	String getWinner();
	
	int getWinnerScore();
	
	int getLoserScore();
	
	Date getDate();
	
	public String getLoser();
}
