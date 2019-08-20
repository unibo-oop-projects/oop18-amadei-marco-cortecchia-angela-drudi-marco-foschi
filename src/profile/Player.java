package profile;

import logic.MatchScore;
import java.util.*;
import settings.MatchSettings.Difficulty;;

public interface Player {
	
	Difficulty getDiff();
	
	MatchScore getScore();
	
	String getWinner();
	
	Date getDate();
}
