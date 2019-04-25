package piece;

import java.util.List;

import board.Board;
import board.BoardPosition;
import board.GenericBoard;
import player.PlayerColor;

public class Rook extends AbstractPiece{

	public Rook() {
		super();
	}
	
	public Rook(PlayerColor owner, BoardPosition position) {
		super(owner, position);
	}

	@Override
	public List<BoardPosition> getPossibleMoves(GenericBoard board, BoardPosition position) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getIcon() {
		return "Rook.png";
	}
}
