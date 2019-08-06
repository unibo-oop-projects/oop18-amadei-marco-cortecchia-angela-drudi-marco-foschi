package profile;

import settings.GlobalSettings;
import settings.GameSettings.Difficulty;

public interface Player {

	String getUser();
	
	int getPoints();
	
	int getNMoves();
	
	boolean getVictory();
	
	settings.GameSettings.Difficulty getDIfDifficulty();
	
	//TODO Data getTime(); //per prendere il giorno e l'orario della partita
	
	//TODO metodo per prendere il tempo impiegato nella partita
	
	void printPlayerInfo();
}
