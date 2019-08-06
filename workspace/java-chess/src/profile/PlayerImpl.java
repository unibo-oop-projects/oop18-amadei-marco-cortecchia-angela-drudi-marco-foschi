package profile;

import settings.GameSettings.Difficulty;
import player.User;

//TODO ADD A METHOD TO SUM THE GAMES WON AND THE GAMES LOST

public class PlayerImpl implements Player {

	
	//TODO THIS CLASS IS JUST FOR ONE GAME I THINK, IT SHOULDN'T WORK FOR MORE THAN ONE GAME
	//TODO NEED TO CREATE A USER CLASS, WITH HIS GENERICS.
	
	public static String username;
	public int points;
	public final boolean victory;
	public final int nMoves;
	public final settings.MatchSettings.Difficulty diff;
	
	public PlayerImpl(final int points, final boolean victory, final int nMoves) {
		this.username = player.UserImpl.username;
		this.points = points;
		this.nMoves = nMoves;
		this.victory = victory;
		this.diff = player.UserImpl.difficulty;
	}

	@Override
	public String getUser() {
		return username;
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

	@Override
	public void printPlayerInfo() {
		System.out.println("Username: " + this.username);
		System.out.println("Points: " + this.points);
		System.out.println("Number of moves: " + this.nMoves);
		System.out.println("Did the player won? " + this.victory);
		System.out.println("Difficulty: " + this.diff); //TODO SE E' CONTRO L'AI
	}

	@Override
	public Difficulty getDIfDifficulty() {
		return diff;
	}
}
