package piece;

import java.util.List;

import board.Board;
import board.BoardPosition;
import board.GenericBoard;
import player.PlayerColor;

public class Knight extends AbstractPiece{

	public Knight() {
		super();
	}
	
	public Knight(PlayerColor owner, BoardPosition position) {
		super(owner, position);
	}

	@Override
	public List<BoardPosition> getPossibleMoves(GenericBoard board, BoardPosition position, PlayerColor player) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getIcon() {
		return "Knight.png";
	}
}
