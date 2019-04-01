package logic;

import player.PlayerColor;

public interface StrategyLogicGame {
	
	boolean chess();//controllo se è scacco
	
	void changeRounders();//cambia il turbo del giocatore
	
	void getRounder();//restituisce il turno del giocatore
	
	boolean checkMate();//controlla se è scacco matto
	
	PlayerColor win();//ritorna chi ha vinto
		
	void populationChessBoard();//ad inizio partita mi popola la mia 
	
	int getScore();// restituisce il punteggio in base all apedine mangiate
	
	void move();// se ho mosso disabilito le celle degli altri giocatori 
		
}
