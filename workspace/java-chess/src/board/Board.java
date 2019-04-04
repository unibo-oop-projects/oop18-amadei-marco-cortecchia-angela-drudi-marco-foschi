package board;

import java.util.ArrayList;

import piece.Cell;
import player.PlayerColor;

/**
 * @author scala
 * questa interfaccia è piu o meno la base per le classi che saranno 
 * standard (la classica scacchiera 8x8) oppure quella a 
 * croce (che stavo pensando si potrebbe fare 1v3 o 2v2)
 * 
 * per scrivere l intestazione dei metodi ho bisogno di acrivere qualche nome
 * se poi comabiano mi adatto, nessun problem
 * 
 */
public interface Board {
	
	/**
	 * questo controlla se con lo stato attuale della scacchiera
	 * il giocatore p è sotto scacco
	 * 
	 * @param p il giocatore da controllare
	 * @return se lo è o meno
	 */
	boolean isInCheck(PlayerColor p);
	
	/**
	 * controlla se lo scacco è anche matto
	 */
	boolean checkIsMate(PlayerColor p); /*il giocatore dovrebbe essere lo stesso*/
	
	/**
	 * ritorna sostanzialmente lo stato della scacchiera
	 * @return
	 */
	ArrayList<ArrayList<Cell>> getFullBoardState();
	
	
	

}
