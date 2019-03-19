package piece;

import java.util.List;

import board.BoardInterface;
import board.BoardPosition;
import player.PlayerColor;

public class Pawns extends AbstractPiece{

	public Pawns(PlayerColor owner, BoardPosition position) {
		super(owner, position);
	}

	@Override
	public List<BoardPosition> getPossibleMoves(BoardInterface board, BoardPosition position) {
		// TODO Auto-generated method stub
		return null;
	}

}
