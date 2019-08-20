package profile;

import static org.junit.jupiter.api.Assertions.*;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import logic.MatchScore;

class TestHistoryImpl {


	@Test
	void test() throws IOException {
		HistoryImpl rank = new HistoryImpl();
		
		rank.addMatch(new PlayerImpl(new MatchScore("x", 1, "y", 2)));
		rank.addMatch(new PlayerImpl(new MatchScore("t", 4, "z", 3)));
		rank.serialize();	
		
		rank.matches.clear();
		try {
			rank=HistoryImpl.deserialize();
			if (rank.matches.size()>0)
				System.out.println(rank.matches.get(0).getWinner()+" <- caricato almeno 1 match");
			else
				System.out.println("Nessun match trovato!");
			assertTrue(rank.matches.size()>0);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
	
	@Test
	void test2() throws IOException, ClassNotFoundException {
		HistoryImpl hist = HistoryImpl.deserialize();
		hist.toString();
		System.out.println(hist.matches.get(0).getWinner());
		System.out.println(hist.matches.get(1).getWinner());
	}
	
	@Test
	void test3() throws IOException, ClassNotFoundException,IndexOutOfBoundsException{
		HistoryImpl hist = HistoryImpl.deserialize();
		hist.deleteHistory();
		hist.matches.toString();
		assertEquals(0, hist.matches.size());
	}
}

//assertequal delete match, deve funzionare 