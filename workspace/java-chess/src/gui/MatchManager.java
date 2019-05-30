package gui;

import gui.BoardGUI;
import logic.LogicGame;
import logic.PlayerType;
import settings.MatchSettings.Difficulty;
import settings.MatchSettings.GameMode;
import settings.MatchSettings.GameTime;

public class MatchManager {
	private LogicGame gameLogic;
	String resourcesPath="standard";
	GameTime timeSettings;
	PlayerType players[];
	
	BoardGUI currentBoardGUI=null;
	
	public MatchManager(Difficulty diff,GameMode gameMode,String skinPath, GameTime timeSettings, PlayerType players[])
	{
		//override settings difficulty
		//set up stuff
		this.resourcesPath=skinPath;
		this.timeSettings=timeSettings;
		this.players=players;
		
		//SCOMMENTA QUANDO PRONTA!!!!!!!!!!!!!!!!!!!!
		//gameLogic=new LogicGame(players);

		currentBoardGUI=new BoardGUI(this);
	}
	
	//Chiamata quando è finito il match
	public void NextMatch()
	{
		
	}
	
}
