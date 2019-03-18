package piece;

import java.util.List;

import board.BoardInterface;
import board.BoardPosition;

public interface Piece{

	public Player getOwner();
	
	public abstract List<BoardPosition> getPossibleMoves(BoardInterface board, BoardPosition position);
}
