package player;

import settings.GameSettings.Difficulty;

public interface User {

	String getUser(String user);
	
	settings.MatchSettings.Difficulty getDifficulty();
	
	enum PlayerColor{
		WHITE,
		BLACK;
	}
	
	PlayerColor getColor();
}
