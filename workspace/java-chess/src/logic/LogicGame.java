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
	
	
	
	int numberplayer;//numero i giocatori con cui voglio fare la partita(2,3,4,5,6 ecc
	
	public static PlayerColor currentPlayer;//giocatore che deve fare la mossa
	
	public static Set<Piece>eat=new HashSet<>();//sono i pezzi mangiati di tutti i giocatori
	
	//sono tutte le mosse possibili da ogni pezzo
	public static Map<Piece,List<BoardPosition>>pieceDoMove=new HashMap<>();
	
	public static StandardBoard chessBoard;//la mia scacchiera
	
	PlayerLogic logic;
	
	
	
	public LogicGame(int numeroGiocatoriRichiesti) {
		
		if (numeroGiocatoriRichiesti<=1) {
			
			//mi deve dare un eccezione perchè non si puo avere solo un giocatore 
			System.out.println("Error, min 2");
			throw new IllegalArgumentException();
		}
		this.numberplayer=numeroGiocatoriRichiesti;
		logic=new PlayerLogic();
		
	}

	@Override
	public void changeRounders() {
		currentPlayer=getOpponent();
	}

	private PlayerColor getOpponent() {
		if(currentPlayer.equals(PlayerColor.WHITE))
			return PlayerColor.BLACK;
		else
			return PlayerColor.WHITE;
					
	}
	//se non ci sono pezzi che posso muovere del mio colore vuol dire che ho perso
	@Override
	public boolean checkMate() {
		
		for(Piece a: pieceDoMove.keySet()) {
			if(a.getOwner()==currentPlayer)
				return false;
		}
		return true;
	}

	@Override
	public PlayerColor getRounder() {
		return currentPlayer;
	}

	@Override
	public PlayerColor win() {
		// TODO Auto-generated method stub
		 if(checkMate())
			 return getOpponent();
		 else return null;
	}
	
	public StandardBoard getChessBoard() {
		return chessBoard;
	}
	
	public void setChessBoard(StandardBoard chessBoard) {
		 this.chessBoard=chessBoard;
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

	@Override
	public void DoMove(BoardPosition myPosition, BoardPosition nextPosition) {
		boolean m=false;
		try {
				if(checkMate()) {
					System.out.println("ha vinto il giocatore "+win().toString());
				}
				else{
					m=logic.move(myPosition, nextPosition);
					//se è giusto mi cambia turno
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
		for(ArrayList<Cell>a:chessBoard.getBoard()) {
			for(Cell b:a) {
				if(b.getPiece().isPresent())
					pieceDoMove.put(b.getPiece().get(),b.getPiece().get().getPossibleMoves(chessBoard, b.getBoardPosition()));
			}
		}
		
	}
	
}


