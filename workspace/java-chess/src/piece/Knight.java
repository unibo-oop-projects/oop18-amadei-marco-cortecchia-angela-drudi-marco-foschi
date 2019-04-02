package piece;

import java.util.List;

import board.Board;
import board.BoardPosition;
import player.PlayerColor;

public class Knight extends AbstractPiece{

<<<<<<< HEAD
	public Knight() {
		super();
	}
	
	public Knight(PlayerColor owner, BoardPosition position) {
		super(owner, position);
	}

	@Override
	public List<BoardPosition> getPossibleMoves(Board board, BoardPosition position) {
		// TODO Auto-generated method stub
		return null;
	}

=======
	public Knight(PlayerColor owner, BoardPosition position) {
		super(owner, position);
	}

	@Override
	public List<BoardPosition> getPossibleMoves(Board board, BoardPosition position) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getIcon() {
		return "Knight.png";
	}
>>>>>>> branch 'master' of https://marcodrudi@bitbucket.org/java_chess_team/java-chess.git
}
