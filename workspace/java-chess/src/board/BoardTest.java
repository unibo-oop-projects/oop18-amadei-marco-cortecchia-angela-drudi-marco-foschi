package board;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;

class BoardTest {

	@Test
	void test() throws Exception {
		StandardBoard b = (StandardBoard) BoardSchema.buildBoard(BoardSchema.stdBoard);
		assertEquals(Optional.empty(), b.getBoard().get(3).get(5).getPiece());
	}

}
