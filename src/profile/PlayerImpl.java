package profile;

import settings.MatchSettings.Difficulty;

import java.io.Serializable;
import java.util.Date;

import logic.MatchScore;

public class PlayerImpl implements Player, Serializable {

	private static final long serialVersionUID = 1L;
	public MatchScore scores;
	public Difficulty diff;
	
	public PlayerImpl(MatchScore scores) {
		this.scores = scores;
		this.diff = player.UserImpl.difficulty;
	}
	
	public Difficulty getDiff() {
		return this.diff;
	}

	public String getWinner() {
		if(scores.finalScore1() > scores.finalScore2()) {
			return scores.player1();
		}else {
			return scores.player2();
		}
	}
	
	public String getLoser() {
		if(scores.finalScore1() > scores.finalScore2()) {
			return scores.player2();
		}else {
			return scores.player1();
		}
	}
	
	public int getWinnerScore() {
		if(getWinner() == scores.player1()) {
		return this.scores.finalScore1();
		}else {
			return this.scores.finalScore2();
		}
	}
	
	public int getLoserScore() {
		if(getWinner() != scores.player1()) {
			return scores.finalScore1();
		}else {
			return scores.finalScore2();
		}
	}

	public Date getDate() {
		return scores.getDate();
	}
}
