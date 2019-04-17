package piece;

import java.util.List;

import board.Board;
import board.BoardPosition;
import player.PlayerColor;

public class King extends AbstractPiece{

	public King() {
		super();
	}
	
	public King(PlayerColor owner, BoardPosition position) {
		super(owner, position);
	}

	@Override
	public List<BoardPosition> getPossibleMoves(Board board, BoardPosition position) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getIcon() {
		return "King.png";
	}
}
