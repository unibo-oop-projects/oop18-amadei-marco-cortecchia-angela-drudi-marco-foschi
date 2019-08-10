package ai;

import ai.enums.Option;
import ai.enums.Query;
import ai.enums.QueryType;
import ai.enums.Variant;
import ai.exceptions.StockfishInitException;
import board.GenericBoard;
import player.PlayerColor;
import settings.MatchSettings.Difficulty;

public class AIInterface {

	public void CalculateMove(GenericBoard board, PlayerColor color, Difficulty difficulty) throws StockfishInitException
	{
		String boardToString=board.stringifyStateForAI1v1(color, false, false, false, false,null,1);
		System.out.println(boardToString);
		
		int AIskill=0;
		switch (difficulty)
		{
			case easy:
				AIskill=3;
				break;
			case hard:
				AIskill=18;
				break;
			case normal:
				AIskill=10;
				break;
		}
		
		StockfishClientMK2 client = new StockfishClientMK2.Builder()
		        .setPath("workspace/java-chess/src/ai/engine/")
		        .setOption(Option.Skill_Level, AIskill) // Stockfish skill level 0-20
		        .setVariant(Variant.BMI2)
		        .build();
		
		Query query = new Query.Builder(QueryType.Best_Move)
		        .setFen("rnbqkbnr/pppppppp/8/8/8/8/PPPPPPPP/RNBQKBNR w KQkq - 0 1")
		        .setDepth(12)
		        .build();
		
		Move move = StockfishClientMK2.convertStringToMove(client.thinkOfAMove(query));
		System.out.println(move.toString());
	}
}
