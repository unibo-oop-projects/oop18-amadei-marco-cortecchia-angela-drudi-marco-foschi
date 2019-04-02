package board;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import piece.Bishops;
import piece.Cell;
import piece.CellImpl;
import piece.King;
import piece.Knights;
import piece.Pawns;
import piece.Queen;
import piece.Rooks;
import player.PlayerColor;

public class BoardSchema {
	
	/**
	 * LEGENDA:
	 * [PEZZOGIOCATORE] -> ovvero che 
	 * su ogni riga i caratteri vanno raggruppati per due
	 * poi si legge così
	 * 
	 * P1 = pedone per il giocatore uno... magari il bianco
	 * Q2 = regina nero
	 * N3 = cavallo per un terzo giocatore 
	 * 
	 * - = vuota utilizzabile
	 * . = vuota NON utilizzabile
	 * / = fine riga
	 */
	protected static String stdBoard = ""
			+ "R0N0B0K0Q0B0N0R0/"
			+ "P0P0P0P0P0P0P0P0/"
			+ "----------------/"
			+ "----------------/"
			+ "----------------/"
			+ "----------------/"
			+ "P1P1P1P1P1P1P1P1/"
			+ "R1N1B1K1Q1B1N1R1";

	
	
	
	public static PlayableBoard buildBoard(String boardSchema) throws Exception {
		
		ArrayList<ArrayList<Cell>> wannaBeBoard = new ArrayList<>();
		Iterator<String> rowIterator = Arrays.stream(boardSchema.split("/")).iterator();
	    int i = 0;
	    
		while(rowIterator.hasNext()) {
			i++;
			String row = rowIterator.next();
			
			ArrayList<Cell> wannaBeRow = new ArrayList<>();
			int j =0;
			Iterator<String> columnIterator = Arrays.stream(row.split("")).iterator();
			
			while(columnIterator.hasNext()) {
				j++;
				String pcsString = columnIterator.next() + columnIterator.next();
				
				//ora ho un pezzo e le sue coordinate
				//devo creare la cella
				
				// per come è passata la stringa 
				// il primo pezzo.. sara una torre bianca in 0 0 
				// l ultimo pendone bainco sara in 1 8
				// ecc ..
				
				BoardPosition bp = new BoardPosition(i, j);
				
				switch (pcsString) {
					case "..":{ // cella vuota non riempibile
						wannaBeRow.add(new CellImpl(false,  bp));
						break;
					}
					case "--":{ // cella vuota riempibile
						wannaBeRow.add(new CellImpl(true,  bp));
						break;
					}
					default:{//ovvero se c'è una lettera
						wannaBeRow.add(buildCellWithPiece(pcsString,bp));
						break;
					}
				}
			}
			wannaBeBoard.add(wannaBeRow);
		}
		return new StandardBoard(wannaBeBoard);
	   
	}
	
	private static Cell buildCellWithPiece(String pcReppr, BoardPosition bp) throws Exception {
		PlayerColor pc = null;
		switch (pcReppr.charAt(1)) {
			case '0': {pc = PlayerColor.WHITE; break;}
			case '1': {pc = PlayerColor.BLACK; break;}
			default : throw new Exception("uops,la stringa che rappresenta la tastiera non è stata fatta benissimo ");
		}
		
		switch (pcReppr.charAt(0)) {
			case 'P': return new CellImpl(true, new Pawns(pc, bp), bp);  
			case 'R': return new CellImpl(true, new Rooks(pc, bp), bp);  
			case 'B': return new CellImpl(true, new Bishops(pc, bp), bp);  
			case 'Q': return new CellImpl(true, new Queen(pc, bp), bp);  
			case 'K': return new CellImpl(true, new King(pc, bp), bp);  
			case 'N': return new CellImpl(true, new Knights(pc, bp), bp);  
			default : throw new Exception("uops,la stringa che rappresenta la tastiera non è stata fatta benissimo (ed ha un pezzo che non esiste) ");
		}
	
	}
	 
		
	
	
	
	
}
