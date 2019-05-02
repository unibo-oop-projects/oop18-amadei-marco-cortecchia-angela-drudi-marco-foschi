package piece;

import java.util.List;

import board.BoardPosition;
import board.GenericBoard;
import player.PlayerColor;

public class Pawn extends AbstractPiece{

	public Pawn() {
		super();
	}
	
	public Pawn(PlayerColor owner, BoardPosition position) {
		super(owner, position);
	}

	@Override
	public List<BoardPosition> getPossibleMoves(GenericBoard board, BoardPosition position, PlayerColor player) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getIcon() {
		return "Pawn.png";
	}

	@Override
	public int getScore() {
		return 1;
	}
}
