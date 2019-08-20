package player;

import settings.MatchSettings.Difficulty;
/**
 * 
 * @author Angela Cortecchia
 *
 */
public class UserImpl implements User {
	 
	public String username;
	public static Difficulty difficulty;
	public ColorPlayer color;
	
	public UserImpl(final String name, final Difficulty diff, final ColorPlayer color) {
		this.username = name;
		UserImpl.difficulty = diff;
		this.color = color;
	}
	
	public String getUser() {
		return this.username;
	}
	 
	public Difficulty getDifficulty() {
		return UserImpl.difficulty;
	}
	 
	public ColorPlayer getColor() {
		return this.color;
	}
}
