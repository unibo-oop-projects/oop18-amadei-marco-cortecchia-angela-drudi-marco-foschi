package test;

import board.BoardSchema;
import board.GenericBoard;

public class TestLogicGame {
	
	String chessMateBoard = ""
			+ "R1------K0------/"
			+ "--Q1------------/"
			+ "----------------/"
			+ "----------------/"
			+ "----------------/"
			+ "----------------/"
			+ "----------------/"
			+ "--------K1------";
	
	String chessBoard = ""
			+ "------Q0K0----Q1/"
			+ "----------------/"
			+ "----------------/"
			+ "----------------/"
			+ "----------------/"
			+ "----------------/"
			+ "----------------/"
			+ "--------K1------";
	
	String normalBoard = ""
			+ "--------K0------/"
			+ "----------------/"
			+ "----------------/"
			+ "----------------/"
			+ "--N1------------/"
			+ "----------------/"
			+ "----------------/"
			+ "--------K1------";

	
	@Test
	void TestCreateBoard() {
		new GenericBoard(BoardSchema.buildBoard(chessMateBoard));
		new GenericBoard(BoardSchema.buildBoard(chessBoard));
		new GenericBoard(BoardSchema.buildBoard(normalBoard));
	}
	
	void TestChessMate() {
		
	}
}
