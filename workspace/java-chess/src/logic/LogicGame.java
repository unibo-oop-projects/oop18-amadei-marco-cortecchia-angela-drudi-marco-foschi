package logic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import board.BoardPosition;
import board.StandardBoard;
import piece.Bishop;
import piece.Cell;
import piece.CellImpl;
import piece.King;
import piece.Knight;
import piece.Pawn;
import piece.Piece;
import piece.Queen;
import piece.Rook;
import player.PlayerColor;

public class LogicGame implements StrategyLogicGame{
	
	/*
	 * PROBLEMA (GIA RISOLTO):
	 * Tutte le cose statiche sono state rimosse.
	 * le cose statiche sono condivise tra partite contemporane, incasinando l'una con l'altra.
	 * Inoltre non era possibile fare riferimento ad una istanza di LogicGame che comunque veniva creata!
	 */
	
	private int numberplayer;//numero i giocatori con cui voglio fare la partita(2,3,4,5,6 ecc
	
	private int turno=0;
	
	//public static PlayerColor currentPlayer;//giocatore che deve fare la mossa
	
	public  Set<Piece>eat=new HashSet<>();//sono i pezzi mangiati di tutti i giocatori
	
	//sono tutte le mosse possibili da ogni pezzo
	public  Map<Piece,List<BoardPosition>>pieceDoMove=new HashMap<>();
	
	public StandardBoard chessBoard;//la mia scacchiera
	
	PlayerLogic logic;
	
	
	
	public LogicGame(int numeroGiocatoriRichiesti) {
		
		if (numeroGiocatoriRichiesti<=1) {
			
			//mi deve dare un eccezione perchÃ¨ non si puo avere solo un giocatore 
			System.out.println("Error, min 2");
			throw new IllegalArgumentException();
		}
		this.numberplayer=numeroGiocatoriRichiesti;
		logic=new PlayerLogic(this);
		
	}

	@Override
	public void changeRounders() {
		turno++;
		//currentPlayer=getOpponent();
	}

	private PlayerColor getOpponent() {
		if(getCurrentPlayer()==PlayerColor.WHITE.getNum())
			return PlayerColor.BLACK;
		else
			return PlayerColor.WHITE;
					
	}
	//se non ci sono pezzi che posso muovere del mio colore vuol dire che ho perso
	@Override
	public boolean checkMate() {
		
		for(Piece a: pieceDoMove.keySet()) {
			if(a.getOwner()==getCurrentPlayerColor())
				return false;
		}
		return true;
	}

	@Override
	public PlayerColor getRounder() {
		return getCurrentPlayerColor();
	}

	@Override
	public PlayerColor win() {
		 if(checkMate())
			 return getOpponent();
		 else return null;
	}
	
	public StandardBoard getChessBoard() {
		return chessBoard;
	}
	
	public void setChessBoard(StandardBoard chessBoard) {
		 this.chessBoard=chessBoard;
			updateListDoMove();
	}
	
	
	@Override
	public int getScore(PlayerColor color) {// non ho la classe pezzo
		int score=0;
		for(Piece a:eat) {
			if(a.getOwner()==color)
				score=score+a.getScore();
		}
		return score;		
	}

	/*
	 * PROBLEMA:
	 * Non è possibile testare la partita se drudi non finisce le sue cose
	 * SOLUZIONE
	 * introdotta variabile checkCanMoveThere, in modo che per test venga chiamato questo metodo con quella funzione settata per falza cosi
	 * cosi che il tuo metodo eviti di controllare se è scacco e altre robe inutili se tanto non funziona nulla.
	 * Quando tutto andrà, quando chiamerò questa funzione setterò checkcanMove a true, così funzionerà tutta
	 */
	@Override
	public void DoMove(BoardPosition myPosition, BoardPosition nextPosition, boolean checkCanMoveThere) {
		boolean m=false;
		try {
				if(checkCanMoveThere && checkMate()) {
					System.out.println("ha vinto il giocatore "+win().toString());
				}
				else{
					m=logic.move(myPosition, nextPosition,checkCanMoveThere);
					//se Ã¨ giusto mi cambia turno
					if(m) {
						changeRounders();
						//dopo aver cambiato il turno aggiorno le possibili mosse di tutti i giocatori
						pieceDoMove.clear();
						updateListDoMove();
					}
				}						
		} catch (Exception e) {
			System.out.println("ERROR");
			e.printStackTrace();
		}
		
	}	
	
	private void updateListDoMove() {
		for(Cell[] a:chessBoard.getCellMatrix()) {
			for(Cell b:a) {
				if(b.getPiece().isPresent())
					pieceDoMove.put(b.getPiece().get(),b.getPiece().get().getPossibleMoves(chessBoard));
			}
		}
		
	}
	
	public int getCurrentPlayer()
	{
		return turno%numberplayer;
	}
	public PlayerColor getCurrentPlayerColor()
	{
		return PlayerColor.values()[turno%numberplayer];
	}
	
	public int getCurrentTurn()
	{		
		return turno+1;
	}
}


