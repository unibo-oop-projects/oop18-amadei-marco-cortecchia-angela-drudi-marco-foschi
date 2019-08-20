package profile;

import settings.MatchSettings.Difficulty;

import java.io.Serializable;
import logic.MatchScore;
import java.util.*;

public class PlayerImpl implements Player, Serializable {

	private static final long serialVersionUID = 1L;
	public MatchScore scores;
	public boolean victory;
	public Difficulty diff;
	
	public PlayerImpl(MatchScore scores) {
		this.scores = scores;
		this.diff = player.UserImpl.difficulty;
	}
	
	public Difficulty getDiff() {
		return this.diff;
	}
	
	public MatchScore getScore() {
		return this.scores;
	}

	public String getWinner() {
		if(scores.finalScore1() > scores.finalScore2()) {
			return scores.player1();
		}else {
			return scores.player2();
		}
	}

	public Date getDate() {
		Date date1 = new Date();
		return date1;
	}
}
