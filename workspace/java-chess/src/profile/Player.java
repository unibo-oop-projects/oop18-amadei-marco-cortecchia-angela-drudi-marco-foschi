package profile;

import settings.GlobalSettings;
import settings.GameSettings.Difficulty;

public interface Player {
	
	int getPoints();
	
	int getNMoves();
	
	boolean getVictory();
	
	//TODO Data getTime(); //per prendere il giorno e l'orario della partita
	
	//TODO metodo per prendere il tempo impiegato nella partita
}
