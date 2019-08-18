package logic;

import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

import ai.AIInterface;
import ai.Move;
import ai.exceptions.StockfishInitException;
import board.BoardPosition;
import board.StandardBoard;
import gui.MatchManager;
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
	
	private int numberplayer;//numero i giocatori con cui voglio fare la partita(2,3,4,5,6 ecc
	
	private int turno=0;
	
	//public static PlayerColor currentPlayer;//giocatore che deve fare la mossa
	
	public  Set<Piece>eat=new HashSet<>();//sono i pezzi mangiati di tutti i giocatori
	
	//sono tutte le mosse possibili da ogni pezzo
	public  Map<Piece,List<BoardPosition>>pieceDoMove=new HashMap<>();
	
	public StandardBoard chessBoard;//la mia scacchiera
	
	PlayerLogic logic;
	MatchManager matchManager;
	
	public boolean gameEnded=false;
	
	
	
	public LogicGame(int numeroGiocatoriRichiesti, MatchManager manager) {
		
		if (numeroGiocatoriRichiesti<=1) {
			
			//mi deve dare un eccezione perchÃ¨ non si puo avere solo un giocatore 
			System.out.println("Error, min 2");
			throw new IllegalArgumentException();
		}
		this.numberplayer=numeroGiocatoriRichiesti;
		logic=new PlayerLogic(this);
		this.matchManager=manager;

		try {
			StartTurn();
		} catch (MalformedURLException | StockfishInitException | InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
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
	
	
	public boolean isPlayerTurn()
	{
		return playerTurn;
	}
	boolean playerTurn=false;
	public void StartTurn() throws MalformedURLException, StockfishInitException, InterruptedException
	{
		playerTurn=false;
		if (matchManager.players[getCurrentPlayer()].isAi)
		{
			AiDoMove();
		}
		else
		{
			playerTurn=true;
			return;
		}
	}
	
	public void AiDoMove() throws MalformedURLException, StockfishInitException, InterruptedException
	{
		if(checkMate()) {
			System.out.println("ha vinto il giocatore "+win().toString());
			gameEnded=true;
			return;
		}
		else{
			BoardPosition whiteKingPosition= logic.isKing(chessBoard.getBoardState(), PlayerColor.WHITE);
			BoardPosition blackKingPosition= logic.isKing(chessBoard.getBoardState(), PlayerColor.BLACK);
			boolean blackCanShortCastle=blackKingPosition!=null? ((King)chessBoard.getPieceAt(blackKingPosition).get()).canShortCastle(chessBoard):false;
			boolean blackCanLongCastle=blackKingPosition!=null? ((King)chessBoard.getPieceAt(blackKingPosition).get()).canLongCastle(chessBoard):false;
			boolean whiteCanShortCastle=blackKingPosition!=null? ((King)chessBoard.getPieceAt(whiteKingPosition).get()).canShortCastle(chessBoard):false;
			boolean whiteCanLongCastle=blackKingPosition!=null? ((King)chessBoard.getPieceAt(whiteKingPosition).get()).canLongCastle(chessBoard):false;
			
			AIInterface ai = new AIInterface();
			Move move =ai.calculateMove(chessBoard,getCurrentPlayerColor(), matchManager.difficulty, whiteCanShortCastle, whiteCanLongCastle, blackCanShortCastle, blackCanLongCastle, null,turno);
			
			logic.MovePiece(chessBoard.getBoardState(),move.getFrom(),move.getTo());
			//se tocca ancora alla IA richiama questa


			changeRounders();
			//dopo aver cambiato il turno aggiorno le possibili mosse di tutti i giocatori
			pieceDoMove.clear();
			updateListDoMove();

			StartTurn();
		}	
	}

	@Override
	public void DoMove(BoardPosition myPosition, BoardPosition nextPosition, boolean checkCanMoveThere) {
		boolean m=false;
		try {
				if(checkCanMoveThere && checkMate()) {
					System.out.println("ha vinto il giocatore "+win().toString());
					gameEnded=true;
					return;
				}
				else{
					m=logic.move(myPosition, nextPosition,checkCanMoveThere);
					//se Ã¨ giusto mi cambia turno
					if(m) {

						changeRounders();
						//dopo aver cambiato il turno aggiorno le possibili mosse di tutti i giocatori
						pieceDoMove.clear();
						updateListDoMove();
						
						StartTurn();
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