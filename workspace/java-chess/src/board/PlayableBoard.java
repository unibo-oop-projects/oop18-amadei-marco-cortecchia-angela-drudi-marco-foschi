package board;

import java.util.ArrayList;
import java.util.List;

import piece.Cell;


public abstract class PlayableBoard {
	
	private ArrayList<ArrayList<Cell>> board = new ArrayList<ArrayList<Cell>>();

	//ritorna il numero di colonne se fosse quadrata
	private Integer squaredColumns = 0;

	//ritorna il numero di righe se fosse quadrata
	private Integer squaredRows = 0;
	
	public PlayableBoard(Integer columns, Integer rows) {
		this.squaredColumns = columns;
		this.squaredRows = rows;
	}
	
	public ArrayList<ArrayList<Cell>> getBoard() {
		return board;
	}

	public void setBoard(ArrayList<ArrayList<Cell>> board) {
		this.board = board;
	} 
	
	// --> FixedSizeList dovrei portarla da org.apache.commons
	
	//private abstract String boardToString();

}
