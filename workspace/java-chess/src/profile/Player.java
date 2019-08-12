package profile;

import settings.GlobalSettings;
import settings.GameSettings.Difficulty;
import settings.GameSetting.Difficulty;

public interface Player {
	
	string getName();
	
	DIfficulty getDiff();
	
	int getPoints();
	
	int getNMoves();
	
	boolean getVictory();
	
	//TODO Data getTime(); //per prendere il giorno e l'orario della partita
	
	//TODO metodo per prendere il tempo impiegato nella partita
}
