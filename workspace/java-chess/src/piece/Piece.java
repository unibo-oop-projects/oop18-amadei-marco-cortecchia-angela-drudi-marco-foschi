package piece;

import java.util.List;

import board.BoardInterface;
import board.BoardPosition;
import player.PlayerColor;

public interface Piece{

	public PlayerColor getOwner();
	
	public abstract List<BoardPosition> getPossibleMoves(BoardInterface board, BoardPosition position);
}