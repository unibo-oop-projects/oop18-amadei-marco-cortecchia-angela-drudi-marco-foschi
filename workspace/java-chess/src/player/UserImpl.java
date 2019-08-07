package player;

import settings.MatchSettings.Difficulty;

public class UserImpl implements User {
	 
	public static String username;
	public static Difficulty difficulty;
	public static ColorPlayer color;
	
	public UserImpl(final String name, final Difficulty diff, final ColorPlayer color) {
		this.username = name;
		this.difficulty = diff;
		this.color = color;
	}
	
	public String getUser() {
		return this.username;
	}
	 
	public Difficulty getDifficulty() {
		return this.difficulty;
	}
	 
	public ColorPlayer getColor() {
		return this.color;
	}
}
