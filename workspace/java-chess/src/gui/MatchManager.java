package gui;

import java.util.ArrayList;

import board.StandardBoard;
import gui.BoardGUI;
import logic.LogicGame;
import logic.PlayerType;
import piece.Cell;
import piece.Piece;
import settings.MatchSettings.Difficulty;
import settings.MatchSettings.GameMode;
import settings.MatchSettings.GameTime;

public class MatchManager {
	private LogicGame gameLogic;
	String resourcesPath="standard";
	GameTime timeSettings;
	public PlayerType players[];
	public Difficulty difficulty;
	
	BoardGUI currentBoardGUI=null;
	
	public MatchManager(Difficulty diff,GameMode gameMode,String skinPath, GameTime timeSettings, PlayerType players[]) throws Exception
	{
		difficulty=diff;
		//set up stuff
		this.resourcesPath=skinPath;
		this.timeSettings=timeSettings;
		this.players=players;
		
		//SCOMMENTA QUANDO PRONTA!!!!!!!!!!!!!!!!!!!!
		gameLogic=new LogicGame(players.length,this);
		gameLogic.setChessBoard(new StandardBoard());

		currentBoardGUI=new BoardGUI(this);
	}
	
	public StandardBoard getBoard()
	{
		return gameLogic.getChessBoard();
	}
	
	//Chiamata quando è finito il match
	public void NextMatch()
	{
		
	}
	
	public LogicGame getGameLogic()
	{
		return gameLogic;
	}
}
