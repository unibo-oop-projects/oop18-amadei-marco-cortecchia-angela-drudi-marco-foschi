package piece;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import board.BoardPosition;
import board.GenericBoard;
import player.PlayerColor;

public class King extends AbstractPiece{

	private boolean isFirst;
	
	public King() {
		super();
	}
	
	public King(PlayerColor owner, BoardPosition position) {
		super(owner, position);
		this.isFirst = true;
	}

	@Override
	public List<BoardPosition> getPossibleMoves(GenericBoard board) {
		List<BoardPosition> possibleMoves = new ArrayList<>();
		possibleMoves.add(new BoardPosition(position.getX()+1, position.getY()));
		possibleMoves.add(new BoardPosition(position.getX()-1, position.getY()));
		possibleMoves.add(new BoardPosition(position.getX(), position.getY()+1));
		possibleMoves.add(new BoardPosition(position.getX(), position.getY()-1));
		possibleMoves.add(new BoardPosition(position.getX()+1, position.getY()-1));
		possibleMoves.add(new BoardPosition(position.getX()-1, position.getY()+1));
		possibleMoves.add(new BoardPosition(position.getX()-1, position.getY()-1));
		possibleMoves.add(new BoardPosition(position.getX()+1, position.getY()+1));
		possibleMoves = possibleMoves.stream().filter(x -> x.isValidClassicBoardPositions())
							  .filter(x -> !board.getPieceColorAtPosition(x).isPresent() || !board.getPieceColorAtPosition(x).get().equals(this.owner))
							  .collect(Collectors.toList());
		return possibleMoves;
	}

	@Override
	public String getIcon() {
		return "King.png";
	}

	@Override
	public int getScore() {
		return 10;
	}
	
	@Override
	public String toString() {
		return "k";
	}
	
	public boolean getIsFirst() {
		return this.isFirst;
	}
	
	public void markIsFirst() {
		this.isFirst = false;
	}
}
