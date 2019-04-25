package board;


import java.util.Optional;

import piece.Piece;
import player.PlayerColor;

public interface Board {
	
	public Optional<PlayerColor> getPieceColorAtPosition(BoardPosition bp);
	
	public boolean checkPlayersHasMinimumPieces();
	
	public boolean playersKingIsInCheck();
	
	public boolean playersKingIsInCheckMate(); 
	
	public boolean matchIsInStaleMate();
	
	public void movePiece(BoardPosition from, BoardPosition to) throws Exception;
	
	public Optional<Piece> getPieceAt(BoardPosition bp);
	

}
