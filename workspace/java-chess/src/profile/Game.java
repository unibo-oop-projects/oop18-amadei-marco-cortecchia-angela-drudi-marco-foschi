package profile;

public interface Game {

	void getNamePlayers(String pl1, String pl2);
	
	void getDifficulty();
	
	void getTimePlayer1();
	
	void getTimePlayer2();
	
	void getWinner();
	
	void getPoints(int pl1, int pl2);
	
	void getDate();
}
