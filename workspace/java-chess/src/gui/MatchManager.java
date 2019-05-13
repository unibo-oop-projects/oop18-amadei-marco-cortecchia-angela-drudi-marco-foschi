package gui;

/*
 * Amadei Marco
 * 
 * Questa classe è usata per istanziare una dopo l'altro tutte le partite scondo le configurazioni GUI date
 * Perchè si trova sotto "GUI"?
 * perchè è la classe che si occupa anche di istanziare grafiche per le varie partite in coda
 */

import gui.BoardGUI;
import logic.LogicGame;
import logic.PlayerType;
import settings.MatchSettings;
import settings.MatchSettings.Difficulty;
import settings.MatchSettings.GameMode;
import settings.MatchSettings.GameTime;

public class MatchManager {
	private LogicGame gameLogic;
	String resourcesPath="standard";
	GameTime timeSettings;
	
	BoardGUI currentBoardGUI=null;
	
	public MatchManager(settings.Setting.Difficulty difficulty,GameMode gameMode,String skinPath, GameTime timeSettings, PlayerType players[])
	{
		//override settings difficulty
		//set up stuff
		this.resourcesPath=skinPath;
		this.timeSettings=timeSettings;
		
		//SCOMMENTA QUANDO PRONTA!!!!!!!!!!!!!!!!!!!!
		//LogicGame=new LogicGame(players);

		currentBoardGUI=new BoardGUI(this);
	}
	
	//Chiamata quando è finito il match
	public void NextMatch()
	{
		
	}
	
}
