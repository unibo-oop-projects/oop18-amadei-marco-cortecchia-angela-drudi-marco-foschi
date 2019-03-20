package board;

import java.util.ArrayList;
import java.util.Optional;

import piece.Cell;
import player.PlayerColor;

public class StandardBoard extends PlayableBoard implements Board {
	

	private final static Integer stdBoardSize = 8;
	
	//colonne = lettere
	//righe = numm
	// i bianche partono da a1
	//costruttore per la classica 8x8
	public StandardBoard() {
		super(stdBoardSize, stdBoardSize);
		
		this.setBoard(b);
		
	}
	
	private Cell createCell(char letter, int num, PieceType pt ) {
		//deve giusto tornare una cella
		//le creo nell oerine
	}
	
	@Override
	public boolean isInCheck(PlayerColor p) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean checkIsMate(PlayerColor p) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public ArrayList<ArrayList<Cell>> getFullBoardState() {
		return this.getBoard();
	}

}
