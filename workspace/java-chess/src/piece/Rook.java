package piece;

import java.util.ArrayList;
import java.util.List;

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
	public List<BoardPosition> getPossibleMoves(GenericBoard board, BoardPosition position, PlayerColor player) {
		List<BoardPosition> possibleMoves = new ArrayList<>();
		
		int y = position.getY();
		do {
			possibleMoves.add(new BoardPosition(position.getX(), y));
			y++;
		}while(!board.getPieceColorAtPosition(new BoardPosition(position.getX(), y)).isPresent() 
						&& new BoardPosition(position.getX(), y).isValidClassicBoardPositions());
		possibleMoves.remove(position);
		
		y = position.getY();
		do {
			possibleMoves.add(new BoardPosition(position.getX(), y));
			y--;
		}while(!board.getPieceColorAtPosition(new BoardPosition(position.getX(), y)).isPresent()
						&& new BoardPosition(position.getX(), y).isValidClassicBoardPositions());
		possibleMoves.remove(position);
		
		int x = position.getX();
		do {
			possibleMoves.add(new BoardPosition(x, position.getY()));
			x++;
		}while(!board.getPieceColorAtPosition(new BoardPosition(x, position.getY())).isPresent()
						&& new BoardPosition(x, position.getY()).isValidClassicBoardPositions());
		possibleMoves.remove(position);
		
		x = position.getX();
		do {
			possibleMoves.add(new BoardPosition(x, position.getY()));
			x--;
		}while(!board.getPieceColorAtPosition(new BoardPosition(x, position.getY())).isPresent()
						&& new BoardPosition(x, position.getY()).isValidClassicBoardPositions());
		possibleMoves.remove(position);
		
		return possibleMoves;
	}

	@Override
	public String getIcon() {
		return "Rook.png";
	}
}
