package logic;

import player.PlayerColor;

public class MatchScore {

	PlayerColor player1;
	PlayerColor player2;
	private final int score1;
	private final int score2;
	
	public MatchScore(PlayerColor p1,int score1,PlayerColor p2,int score2) {
		this.player1=p1;
		this.score1=score1;
		this.player2=p2;
		this.score2=score2;		
	}
	
	public int finalScore1() {
		return score1;
	}
	public int finalScore2() {
		return score2;
	}
}
