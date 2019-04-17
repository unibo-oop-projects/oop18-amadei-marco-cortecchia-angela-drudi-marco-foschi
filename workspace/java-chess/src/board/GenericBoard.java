package board;


import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import piece.Cell;
import piece.Knight;
import piece.Piece;
import player.PlayerColor;

public class GenericBoard {
	
	private Integer numColumns;
	private Integer numRows;
	private ArrayList<ArrayList<Cell>> boardState;

	//colonne = lettere
	//righe = numm
	// i bianche partono da a1
	//con 1 .get(num) prendo la riga a quell indice
	//costruttore per la classica 8x8
	/**
	 * 
	 * @param columNumber "numero di lettere"
	 */
	public GenericBoard( ArrayList<ArrayList<Cell>> board ) {
		this.boardState = board;
		this.setColumnsAndRows();
	}
	
	private void setColumnsAndRows() {
		//so gia che è rettangolare.. quindi
		// vado direttamente a prendere i valori
		this.numRows = this.boardState.size();
		this.numColumns = this.boardState.get(0).size();
	}
	
	public Optional<PlayerColor> getPieceColorAtPosition(BoardPosition bp) {
		ArrayList<Cell> row = this.boardState.get(bp.getX());
		Optional<Piece> op = row.get(bp.getY()).getPiece();
		if (op.isEmpty()) return Optional.empty();
		else return Optional.of(op.get().getOwner());
	}
	
	private ArrayList<Piece> getListOfPieces(){
		ArrayList<Piece> pieceList = new ArrayList<Piece>();
		for(ArrayList<Cell> r : this.boardState) {
			for(Cell c : r) {
				//scorro tutti i pezzi
				if(c.getPiece().isPresent())
					pieceList.add(c.getPiece().get());
			}
		}
		return pieceList;
	}

	private Map<PlayerColor, ArrayList<Piece>> splitListOfPieces(){
		//faccio una mappa con tutti i giocatori e una lista di pezzi per giocatore
		Map<PlayerColor, ArrayList<Piece>> pieces = new HashMap<>();
		for(PlayerColor pc : PlayerColor.values()) {
			pieces.put(pc, new ArrayList<Piece>());
		}
		
		//scorro tutti i pezzi, e in mase al colore lo metto nella sua key
		ArrayList<Piece> lp = getListOfPieces();
		for(Piece p : lp) {
			pieces.get(p.getOwner()).add(p);		
		}
		
		return pieces;
	}
	
	private boolean playersHasMinimumPiecesSet(ArrayList<Piece> pl) {
		//ArrayList<Piece> minPiece1 = new ArrayList<>(Array.asList());
		/*
		 * re cavallo alfiere
		 * re alfiere alfiere
		 * re torre
		 * re regina
		 * re cavallo cavallo cavallo
		 */
		return true;
	}
	
	private void checkPlayersHasMinimumPieces() {
		
		Map<PlayerColor, ArrayList<Piece>> piecesSplitted = splitListOfPieces();

		for(PlayerColor pc : PlayerColor.values()) {
			piecesSplitted.get(pc);
		}
	}
	
	public boolean playersKingIsInCheck() {
		return false;
	}
	
	public boolean playersKingIsInCheckMate() {
		return false;
	}
	
	public boolean matchIsInStaleMate() {
		return false;
	}
	
	public void movePiece(BoardPosition from, BoardPosition to) {
		
	}
	
	public Integer getNumColumns() {
		return numColumns;
	}

	public Integer getNumRows() {
		return numRows;
	}

	public ArrayList<ArrayList<Cell>> getBoardState() {
		return boardState;
	}

}
