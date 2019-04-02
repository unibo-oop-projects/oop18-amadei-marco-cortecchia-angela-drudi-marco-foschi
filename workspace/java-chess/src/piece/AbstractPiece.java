package piece;

import java.util.List;

import board.Board;
import board.BoardPosition;
import player.PlayerColor;

public abstract class AbstractPiece implements Piece{

	private final PlayerColor owner;
	private BoardPosition position;
	
	public AbstractPiece(final PlayerColor owner, final BoardPosition position) {
		this.owner = owner;
		this.position = position;
	}
	
	public PlayerColor getOwner() {
		return this.owner;
	}
	
	public abstract List<BoardPosition> getPossibleMoves(Board board, BoardPosition position);
	
	public abstract String getIcon();
}
