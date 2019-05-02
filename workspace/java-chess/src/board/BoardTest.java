package board;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import piece.Cell;
import piece.Piece;
import piece.Rook;
import player.PlayerColor;

class BoardTest {

	@Test
	void checkSomeCellsInStdBoard() throws Exception {
		GenericBoard b = new GenericBoard(BoardSchema.buildBoardStandard());
		assertEquals(Optional.empty(), b.getBoardState().get(3).get(5).getPiece());
		assertNotEquals(Optional.empty(), b.getBoardState().get(0).get(5).getPiece());
	}
	
	@Test
	void stdBoardIsSquare8by8() throws Exception {
		//voglio controllare che la std board venga sempre create quadrata
		ArrayList<ArrayList<Cell>> bs = BoardSchema.buildBoardStandard();
		int numRows = bs.size();
		assertEquals(numRows, 8);
		int numCols = numRows;
		for(List<Cell> r : bs) 
			assertEquals(r.size() , numCols);
		
	}
	
	@Test
	void checkStaleMateInStdBoard() throws Exception{
		GenericBoard b = new GenericBoard(BoardSchema.buildBoardStandard());
		//siccome nessuno ha mosso nulla
		assertFalse(b.matchIsInStaleMate());		
	}
	
	@Test
	void checkBoardPosition() throws Exception{
		GenericBoard b = new GenericBoard(BoardSchema.buildBoardStandard());
		BoardPosition bp = new BoardPosition( "a", 1);

		Optional<Piece> p = b.getPieceAt(bp);
		
		assertFalse(p.isEmpty());
		assertTrue(p.get() instanceof Rook );
		assertEquals(p.get().getOwner(), PlayerColor.WHITE );
			
	}
	
	

}
