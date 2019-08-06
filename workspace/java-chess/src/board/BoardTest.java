package board;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import piece.Cell;
import piece.King;
import piece.Piece;
import piece.Queen;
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
	void checkBoardPositions() throws Exception{
		GenericBoard b = new GenericBoard(BoardSchema.buildBoardStandard());
		Optional<Piece> p;
		BoardPosition bp;

		//pezzo qualsiasi
		bp = new BoardPosition( "a", 1);
		
		p = b.getPieceAt(bp);
		assertFalse(p.isEmpty());
		assertTrue(p.get() instanceof Rook );
		assertEquals(p.get().getOwner(), PlayerColor.WHITE );
		
		//pezzo regine bianca
		bp = new BoardPosition( "d", 1);
		p = b.getPieceAt(bp);
		assertFalse(p.isEmpty());
		assertTrue(p.get() instanceof Queen );
		assertEquals(p.get().getOwner(), PlayerColor.WHITE );
	
		//pezzo regine niera
		bp = new BoardPosition( "d", 8);
		p = b.getPieceAt(bp);
		assertFalse(p.isEmpty());
		assertTrue(p.get() instanceof Queen );
		assertEquals(p.get().getOwner(), PlayerColor.BLACK );
	
	
	}
	
	//questi due test falliscono ancora perche 
	//credo non ci sono le mosse per alcuni pezzi
	@Test
	void checkCheckFirstRound() throws Exception{
		StandardBoard b = new StandardBoard();
		assertFalse(b.playersKingIsInCheck(PlayerColor.WHITE));
		assertFalse(b.playersKingIsInCheck(PlayerColor.BLACK));
		
		String boardSchemaStr   = "--K0Q0--/"
								+ "--------/"
								+ "--------/"
								+ "----K1--";
		GenericBoard b2 = new GenericBoard(BoardSchema.buildBoard(boardSchemaStr));
		assertTrue(b2.playersKingIsInCheck(PlayerColor.BLACK));
					
	}
	
	@Test
	void checkStaleMateInStdBoard() throws Exception{
		GenericBoard b = new GenericBoard(BoardSchema.buildBoardStandard());
		//siccome nessuno ha mosso nulla
		assertFalse(b.matchIsInStaleMate());		
	}
	
	
	@Test
	void checkPositionToStringConversion() throws Exception{
		BoardPosition bp = new BoardPosition( "d", 8);
		BoardPosition bp1 = new BoardPosition( "f", 4);

		assertTrue(bp.toString().contentEquals("d8"));
		assertTrue(bp1.toString().contentEquals("f4"));
		
	}	
	
	@Test
	void checkInitialStringification() throws Exception{
		StandardBoard b = new StandardBoard();
		Optional<Piece> p;
		BoardPosition bp = new BoardPosition( "a", 1);
		
		p = b.getPieceAt(bp);
		assertEquals(p.get().getOwner(), PlayerColor.WHITE );
		
		String fen = b.stringifyStateForAI1v1(
				PlayerColor.WHITE,
				true, 
				true, 
				true, 
				false, 
				null, 
				0);
		System.out.println(fen);
		
		p = b.getPieceAt(bp);
		assertEquals(p.get().getOwner(), PlayerColor.WHITE );
		
		

	}
	
}
