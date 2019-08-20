package ai;

import java.lang.reflect.InvocationTargetException;
import java.net.MalformedURLException;

import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;

import ai.enums.Option;
import ai.enums.Query;
import ai.enums.QueryType;
import ai.enums.Variant;
import ai.exceptions.StockfishInitException;
import board.BoardPosition;
import board.GenericBoard;
import player.PlayerColor;
import settings.CrossPlatformResources;
import settings.MatchSettings.Difficulty;


public class AIInterface {

	
	/**
	 * 
	 * @param board on which to calculate the move
	 * @param color of the player that has to be moved
	 * @param difficulty that the ai has to use
	 * @param whiteCanShortCastle - true if the white can still short castle
	 * @param whiteCanLongCastle - true if the white can still long castle
	 * @param blackCanShortCastle - true if the black can still short castle
	 * @param blackCanLongCastle - true if the black can still long castle
	 * @param behindCaptureEnPassant - the BoardPosition behind a pawn that has just done its double step, null else
	 * @param numberOfMoves - conted from 0 incremented every time a player moves
	 * @return a couple of BoardPosition(s) from/to
	 * @throws StockfishInitException
	 * @throws MalformedURLException
	 * @throws InterruptedException
	 */
	public Move calculateMove(
			GenericBoard board, 
			PlayerColor color, 
			Difficulty difficulty, 
			boolean whiteCanShortCastle,
			boolean whiteCanLongCastle,
			boolean blackCanShortCastle,
			boolean blackCanLongCastle,
			BoardPosition behindCaptureEnPassant,
			int numberOfMoves) throws StockfishInitException, MalformedURLException, InterruptedException{
		

		AIThinkingFrame aitf = new AIThinkingFrame();
		aitf.showDelayAndDestroyARandomGifThread(3).start();
		
		String boardToString = board.stringifyStateForAI1v1(
				color,
				whiteCanShortCastle, whiteCanLongCastle, 
				blackCanShortCastle, blackCanLongCastle,
				behindCaptureEnPassant,numberOfMoves);
		
		int aIskill=3;
		switch (difficulty) {
			case easy: 
				aIskill=4; break;
			case hard:
				aIskill=18; break;
			case normal:
				aIskill=10; break;
		}
		
		StockfishClient client = new StockfishClient.Builder()
		        .setPath(CrossPlatformResources.getResourceFile("/ai/engine/").getPath())
		        //.setPath(getClass().getResource("/ai/engine/").getFile())
		        //.setPath("workspace\\java-chess\\src\\ai\\engine\\")
		        .setOption(Option.Skill_Level, aIskill) // Stockfish skill level 0-20
		        .setVariant(Variant.DEFAULT)
		        .build();
		Query query = new Query.Builder(QueryType.Best_Move)
		        .setFen(boardToString).setDepth(6)
		        .build();
		
		
		



		
		
		

		
		return StockfishClient.convertStringToMove(client.thinkOfAMove(query));
	}
}
