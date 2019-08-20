package profile;

public interface Game {

	String getNamePlayer1();
	
	String getNamePlayer2();
	
	enum Diff{
		EASY,
		MEDIUM,
		HARD
	}
	
	Diff getDifficulty();
	
	void getTimePlayer1();
	
	void getTimePlayer2();
	
	void getWinner();
	
	void getPoints(int pl1, int pl2);
	
	void getDate();
}
