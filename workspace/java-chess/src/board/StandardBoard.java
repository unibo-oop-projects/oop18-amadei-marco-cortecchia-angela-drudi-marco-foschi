package board;

import java.util.ArrayList;
import java.util.Optional;

import piece.AbstractPiece;
import piece.Cell;
import piece.CellImpl;
import piece.Pawns;
import player.PlayerColor;

public class StandardBoard extends PlayableBoard implements Board {
	
	private final static Integer stdBoardSize = 8;
	
	//colonne = lettere
	//righe = numm
	// i bianche partono da a1
	//costruttore per la classica 8x8
	public StandardBoard(ArrayList<ArrayList<Cell>> board) {
		super(stdBoardSize, stdBoardSize);
		
		// torre bianca in a1
		// = new ArrayList<ArrayList<Cell>>();
		// ArrayList<Cell> r = new ArrayList<Cell>();
		// r.add(this.createCell('a', 1, PieceType.ROOK, PlayerColor.WHITE));
		
		
		this.setBoard(board);
	}
	
	/*private ArrayList<Cell> createRow(Integer rowNumber){
		ArrayList<Cell> row = new ArrayList<Cell>();
		String strRow = BoardSchema.getRowSchema(BoardSchema.stdBoard, rowNumber);
		BoardSchema.buildRow(strRow, rowNumber);

		return row;
	}

	private ArrayList<Cell> createRow(Integer rowNumber){
		ArrayList<Cell> row = new ArrayList<Cell>();
		
		switch (rowNumber){
			case 1: { // qualita bianche 
				
				break;
			}
			case 2:{ // pawn bianchi
				
				break;
			},
			case 3: case 4: case 5: case 6:{
				//riga vuolta
				break;
			},
			case 7: { // pawn nere 
				
				break;
			}
			case 8:{ // qualita nere
				
				break;
			},
		
		
		}
		
		return row;
	}
	
	
	private Cell createCell(Character column, Integer row, PieceType pt, PlayerColor color ) {
		AbstractPiece piece = null;
		BoardPosition bp = new BoardPosition(column, row);
		
		switch(pt) {
			case PAWN:{
				piece = new Pawns(color, bp);
				break;
				}
			default: break;
		}
		
		return new CellImpl(true, piece , bp );
	}
	
	private Cell createCell(int column, int row) {
		BoardPosition bp = new BoardPosition(column, row);
		return new CellImpl(true,  bp);
	}*/
	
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
