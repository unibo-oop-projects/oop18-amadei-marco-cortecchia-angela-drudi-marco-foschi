package board;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import piece.Bishop;
import piece.Cell;
import piece.CellImpl;
import piece.King;
import piece.Knight;
import piece.Pawn;
import piece.Queen;
import piece.Rook;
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
	 * 
	 * per come è lavorata la stringa
	 * torre bianca in 00 e torre nera in 88
	 */
	private static String stdBoard = ""
			+ "R0N0B0Q0K0B0N0R0/"
			+ "P0P0P0P0P0P0P0P0/"
			+ "----------------/"
			+ "----------------/"
			+ "----------------/"
			+ "----------------/"
			+ "P1P1P1P1P1P1P1P1/"
			+ "R1N1B1Q1K1B1N1R1";

	
	public static ArrayList<ArrayList<Cell>> buildBoardStandard() throws Exception {
		return BoardSchema.buildBoard(BoardSchema.stdBoard);
	}

	public static ArrayList<ArrayList<Cell>> buildBoard(String boardSchema) throws Exception {
		//qui gli metto tutte le righe
		ArrayList<ArrayList<Cell>> wannaBeBoard = new ArrayList<>();
		//divido tutta la stringa in righe della scacchiera
		Iterator<String> rowIterator = Arrays.stream(boardSchema.split("/")).iterator();
	    int i = 0;
	    int j = 0;
	    
		while(rowIterator.hasNext()) {//scorro riga per riga
			String row = rowIterator.next();
			
			ArrayList<Cell> wannaBeRow = new ArrayList<>();//creo un ph per la riga
			Iterator<String> columnIterator = Arrays.stream(row.split("")).iterator();
			
			while(columnIterator.hasNext()) {
				//prendu due caratteri: uno per il pezzo, uno per il giocatore
				String pcsString = columnIterator.next() + columnIterator.next();
				BoardPosition bp = new BoardPosition(i, j);

				//ora ho un pezzo e le sue coordinate
				//devo creare la cella
							
				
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
				j++;
			}
			j=0;
			wannaBeBoard.add(wannaBeRow);
			i++;
		}

		BoardSchema.checkDimensions(wannaBeBoard);
		
		return wannaBeBoard;
	}
	
	private static void checkDimensions(ArrayList<ArrayList<Cell>> board) throws Exception{
		//deve essere rettangolare.. il resto non mi frega
		int numCols = board.get(0).size(); // prendo la prima riga, e guardo quanti posti ci sono
		for(List<Cell> r : board) 
			assertEquals(r.size() , numCols);
		//poi del numero di righe non mi importa
	}
	
	private static Cell buildCellWithPiece(String pcReppr, BoardPosition bp) throws Exception {
		PlayerColor pc = null;
		switch (pcReppr.charAt(1)) {
			case '0': {pc = PlayerColor.WHITE; break;}
			case '1': {pc = PlayerColor.BLACK; break;}
			default : throw new Exception("uops,la stringa che rappresenta la tastiera non è stata fatta benissimo ");
		}
		
		switch (pcReppr.charAt(0)) {
			case 'P': return new CellImpl(true, new Pawn(pc, bp), bp);  
			case 'R': return new CellImpl(true, new Rook(pc, bp), bp);  
			case 'B': return new CellImpl(true, new Bishop(pc, bp), bp);  
			case 'Q': return new CellImpl(true, new Queen(pc, bp), bp);  
			case 'K': return new CellImpl(true, new King(pc, bp), bp);  
			case 'N': return new CellImpl(true, new Knight(pc, bp), bp);  
			default : throw new Exception("uops,la stringa che rappresenta la tastiera non è stata fatta benissimo (ed ha un pezzo che non esiste) ");
		}
	
	}
	 
		
	
	
	
	
}
