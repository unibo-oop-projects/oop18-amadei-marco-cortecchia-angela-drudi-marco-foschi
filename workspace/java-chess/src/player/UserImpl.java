package player;

import settings.MatchSettings.Difficulty;

public class UserImpl implements User {
	 
	public static String username;
	public static Difficulty difficulty;
	public static PlayerColor color;
	
	public String getUser(String user) {
		return this.username = user;
	}
	 
	public Difficulty getDifficulty() {
		return this.difficulty;
	}
	 
	public PlayerColor getColor() {
		return this.color;
	}
}
