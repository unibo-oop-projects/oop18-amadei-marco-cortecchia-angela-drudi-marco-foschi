package piece;

import java.util.List;

import board.BoardPosition;

public abstract class AbstractPiece implements Piece{

	private final Player owner;
	private BoardPosition position;
	
	public AbstractPiece(final Player owner, final BoardPosition position) {
		this.owner = owner;
		this.position = position;
	}
	
	public Player getOwner() {
		return this.owner;
	}
	
	public abstract List<BoardPosition> getPossibleMoves(BoardInterface board, BoardPosition position);
}
