package piece;

import java.util.List;

import board.Board;
import board.BoardPosition;
import player.PlayerColor;

public interface Piece{

	public PlayerColor getOwner();
	
	public abstract List<BoardPosition> getPossibleMoves(Board board, BoardPosition position);
	
	public String getIcon();
}