package profile;

import settings.Setting;
import settings.Setting.Difficulty;

public interface Player {

	String getUser();
	
	int getPoints();
	
	int getNMoves();
	
	boolean getVictory();
	
	Difficulty getDIfDifficulty();
	
	//Data getTime(); //per prendere il giorno e l'orario della partita
	
	//metodo per prendere il tempo impiegato nella partita
	
	void printPlayerInfo();
}
