package piece;

import java.util.List;

import board.BoardPosition;
import board.GenericBoard;
import player.PlayerColor;

public interface Piece{

	public PlayerColor getOwner();
	
	public BoardPosition getPosition();
	
	public void setPosition(final BoardPosition position);
	
	public abstract List<BoardPosition> getPossibleMoves(GenericBoard board);
	
	public String getIcon();
	
	public int getScore();
	
	public String toString();
}