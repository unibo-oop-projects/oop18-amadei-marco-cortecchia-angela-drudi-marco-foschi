package piece;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import board.BoardPosition;
import board.BoardSchema;
import board.GenericBoard;
import board.StandardBoard;
import player.PlayerColor;

class PieceTest {

	private Piece piece;
	private BoardPosition position;
	
	@Test
	void testPieceBoardPosition( ){
		this.position = new BoardPosition(2, 2);
		this.piece = new Pawn(PlayerColor.BLACK, this.position);
		assertEquals(this.position, this.piece.getPosition());
	}
	
	@Test
	void testPieceOwner() {
		this.position = new BoardPosition(2, 2);
		this.piece = new Pawn(PlayerColor.BLACK, this.position);
		assertEquals(PlayerColor.BLACK, this.piece.getOwner());
	}

}
