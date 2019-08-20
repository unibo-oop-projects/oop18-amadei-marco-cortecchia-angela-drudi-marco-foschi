package player;

import settings.GameSettings.Difficulty;

public interface User {

	String getUser();
	
	settings.MatchSettings.Difficulty getDifficulty();
	
	enum ColorPlayer{
		WHITE,
		BLACK;
	}
	
	ColorPlayer getColor();
}
