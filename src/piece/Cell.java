package piece;

import java.util.Optional;

import board.BoardPosition;

public interface Cell {

	public boolean isValid();
	
	public void enable();
	
	public void disable();
	
	public Optional<Piece> getPiece();
	
	public void setPiece(Optional<Piece> piece);
	
	public BoardPosition getBoardPosition();
}
