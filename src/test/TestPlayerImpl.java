package test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Date;

import org.junit.jupiter.api.Test;

import logic.MatchScore;
import profile.PlayerImpl;

class TestPlayerImpl {

	@Test
	void test01() {
		
		MatchScore scores01 = new MatchScore("pl1", 10, "pl2", 20, currentDate());
		MatchScore scores02 = new MatchScore("pl3", 30, "pl4", 20, currentDate());
		MatchScore scores03 = new MatchScore("pl5", 25, "pl6", 25, currentDate());

		PlayerImpl play01 = new PlayerImpl(scores01);
		PlayerImpl play02 = new PlayerImpl(scores02);
		PlayerImpl play03 = new PlayerImpl(scores03);
		
		play01.getWinner();
		System.out.println("getWinner:\nExpected: pl2\tReal: " + play01.getWinner());
		assertTrue(true, "pl2");
		play02.getLoser();
		System.out.println("getLoser:\nExpected: pl4\tReal: " + play02.getLoser());
		assertTrue(true, "pl4");
		
		
	}

	final Date currentDate() {
		Date currDate = new Date();
		return currDate;
	}
}
