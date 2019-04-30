package profile;

import settings.GlobalSettings;
import settings.GlobalSettings.Difficulty;

//TODO ADD A METHOD TO SUM THE GAMES WON AND THE GAMES LOST

public class PlayerImpl implements Player {

	public final String username;
	public final int points;
	public final boolean victory;
	public final int nMoves;
	public final Difficulty diff;
	
	public PlayerImpl(final String username, final int points, final boolean victory, final int nMoves, final Difficulty diff) {
		this.username = username;
		this.points = points;
		this.nMoves = nMoves;
		this.victory = victory;
		this.diff = diff;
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
