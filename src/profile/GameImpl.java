package profile;

import settings.GlobalSettings;

public class GameImpl implements Game {

	public String namePlayer1;
	public String namePlayer2;
	public Diff difficulty;
	
	
	
	public GameImpl() {
		
	}
	
	@Override
	public String getNamePlayer1() {
		return namePlayer1;
	}
	
	public String getNamePlayer2() {
		return namePlayer2;
	}

	@Override
	public Diff getDifficulty() {
		return this.difficulty;
	}

	@Override
	public void getTimePlayer1() {
		
	}

	@Override
	public void getTimePlayer2() {
		
	}

	@Override
	public void getWinner() {
		
	}

	@Override
	public void getPoints(int pl1, int pl2) {
		
	}

	@Override
	public void getDate() {
		
	}
	
	private boolean isPlayer1Winner() {
		// TODO return 
	}

	
}
