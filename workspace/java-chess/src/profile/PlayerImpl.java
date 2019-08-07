package profile;

import settings.GameSettings.Difficulty;
import player.User;

//TODO ADD A METHOD TO SUM THE GAMES WON AND THE GAMES LOST

public class PlayerImpl implements Player {

	
	//TODO THIS CLASS IS JUST FOR ONE GAME I THINK, IT SHOULDN'T WORK FOR MORE THAN ONE GAME
	//TODO NEED TO CREATE AN USER CLASS, WITH HIS GENERICS.
	
	public static String username;
	public static int points;
	public static boolean victory;
	public static int nMoves;
	public static settings.MatchSettings.Difficulty diff;
	
	public PlayerImpl(final int points, final boolean victory, final int nMoves) {
		this.username = player.UserImpl.username;
		this.points = points;
		this.nMoves = nMoves;
		this.victory = victory;
		this.diff = player.UserImpl.difficulty;
	}

	@Override
	public int getPoints() {
		return points;
	}

	@Override
	public int getNMoves() {
		return nMoves;
	}

	@Override
	public boolean getVictory() {
		return victory;
	}
}
