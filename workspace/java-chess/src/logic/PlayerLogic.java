package logic;

import java.awt.List;
import java.util.ArrayList;
import java.util.Optional;

import board.BoardPosition;
import piece.Cell;
import piece.King;
import piece.Piece;
import player.PlayerColor;

public class PlayerLogic implements StrategyPlayerLogic{
	
	
	//controlla se i tasti premuti e mandati in input sono corretti
	@Override
	public boolean overBoard(BoardPosition myPosition,BoardPosition nextPosition) {
		/**
		 * IMPORTANTE
		 * CORREGGERE BUG
		 * la prima o la terza condizione (getX) è errata
		 */
		if(nextPosition.getX()<7 || nextPosition.getY()<7||myPosition.getX()<7||myPosition.getY()>7)
			return false;
		return true;
		
	}
	
	//controlla se sono in scacco
	@Override
	public boolean chess(PlayerColor myColor) {
		BoardPosition king=isKing(myColor);//mi salvo la posizone del re del colore di cui voglio controllare se sono in scacco
		
		for(Piece piece:LogicGame.pieceDoMove.keySet()) {
			if(LogicGame.pieceDoMove.get(piece).contains(king)) {
				return true;//sotto scacco
			}
		}
		return false;// non sono sotto scacco
		
	}

	//se muovo questo pezzo vado in scacco, quindi non posso muoverlo
	@Override
	public boolean ifImoveIamInCheck(BoardPosition myPosition) {
		//la tengo  come salvataggio	
		ArrayList<ArrayList<Cell>>secondBoard=LogicGame.chessBoard.getBoardState();
		//metto nella scacchiera il pezzo che vorrei muovere a null in modo tale da verificare se sarei in scacco in sua assenza. 
		searchCell(LogicGame.chessBoard.getBoardState(),myPosition).setPiece(null);
		if(chess(LogicGame.currentPlayer)) {
			LogicGame.chessBoard.setBoard(secondBoard);
			return true;
		}
		LogicGame.chessBoard.setBoard(secondBoard);
		
		return false;
	}
	
	//se sono sotto scacco faccio un controllo se sposto il mio pezzo nella nuava posizione lo sono ancora
	public boolean check(BoardPosition myPosition,BoardPosition nextPosition,PlayerColor myColor) {
		
		ArrayList<ArrayList<Cell>>secondBoard=LogicGame.chessBoard.getBoardState();
		//faccio lo spostamento senza guardare se ci possono essere errori
		searchCell(LogicGame.chessBoard.getBoardState(),nextPosition).setPiece(searchCell(LogicGame.chessBoard.getBoardState(),myPosition).getPiece());
		boolean a=chess(myColor);
		
		LogicGame.chessBoard.setBoard(secondBoard);
		return a;
	}
	
	//mi ritorna la posizione del re del colore che voglio 
	private BoardPosition isKing(PlayerColor myPlayerColor) {
		for(ArrayList<Cell>a:LogicGame.chessBoard.getBoardState()) {
			
			for(Cell b:a ) {
				if(b.getPiece().get().getOwner()!=myPlayerColor){
					if(b.getPiece().get() instanceof King) {
						return b.getBoardPosition();
					}
				}

			}
		}
		return null;//se mi ritorna null vuole dire è sbagliato perchè impossibile che non mi trovi il re.
		
		
	}

	@Override
	public boolean myTurn(Cell a) {
		if(LogicGame.currentPlayer==a.getPiece().get().getOwner())
			return true;
		return false;
	}
	 
	 	 
	 //mi ritorna se è occupato da un mio pezzo
	 private boolean occupation(Cell nowCell,Cell nextCell) {
		 if(nextCell.getPiece().isPresent())
			 if(nowCell.getPiece().get().getOwner()==nextCell.getPiece().get().getOwner())
				 return true;
		 return false;
					 
	 }
	 //mi ritorna la cella di quella determinata poosizione
	 public Cell searchCell(ArrayList<ArrayList<Cell>>myBoard,BoardPosition position) {
		 for(ArrayList<Cell>a:myBoard) {
			 for(Cell b:a) {
				 if(b.getBoardPosition().equals(position))
					 return b;
			 }
		 }
		return null;//non ci arriva mai
	 }
	 
	 
	 //movimento
	 public boolean move(BoardPosition myPosition, BoardPosition nextPosition) throws Exception {
		 ArrayList<ArrayList<Cell>> newChessBoard=LogicGame.chessBoard.getBoardState();//utilizzo una chessboard secondaria ogni volta come supporot
		 
		 //controllo se sono accettabili i valori presi
		 if(!overBoard(myPosition,nextPosition)) {
			 return false;
		 }
		 
		 //non ha selezionato una pedina da spostare
		 if(!searchCell(newChessBoard,myPosition).getPiece().isPresent()) {
			 System.out.println("non hai selezionato la pedina");
			 return false;
			 
		 }
		 //controllo se è il mio turno
		 if(!myTurn(searchCell(newChessBoard,myPosition))) {
			  return false;
		  }		 
		 for(ArrayList<Cell> a:newChessBoard) {
			 for(Cell b:a) {
				 if(b.getBoardPosition().equals(myPosition)) {
					 
					 //controlllo se posso fare questa mossa
					 if(!b.getPiece().get().getPossibleMoves(LogicGame.chessBoard, myPosition).contains(nextPosition)) {
						 System.out.println("non posso fare questa mossa con questo pezzo");
						 return false;
					 }
					 
					 //controllo se sono in scacco o se muovo quel pezzo sarei ancora in scacco 
					 if(check(myPosition,nextPosition,searchCell(newChessBoard,myPosition).getPiece().get().getOwner())) {
						 return false;
					 }
					 //controllo se non è ccupato da un mio pezzo
					 if(!occupation(b,searchCell(newChessBoard,nextPosition))) {
						 
						 
						 //se è presente un pezzo dell avversario lo mangio
						 if(searchCell(newChessBoard,nextPosition).getPiece().isPresent()) {
							 
							 //inserisco il pezzo mangiato nella mia lista di pezzi mangiati
							 LogicGame.eat.add(searchCell(newChessBoard,nextPosition).getPiece().get());
							 
							 //se mangio il pezzo cancello il pezzo dalla lista dei movimenti
							 LogicGame.pieceDoMove.remove(searchCell(newChessBoard,nextPosition));
							 
							 //se voglio eliminare il pezzo
							 searchCell(newChessBoard,nextPosition).setPiece(null);
							 							 							 
						 }
						 
						 						 
						 
						 //campio posizione del pezzo --> movimento effettivo
						 b.getPiece().get().setPosition(nextPosition);
						 
						 System.out.println("Sono riuscito a fare lo spostamento");
						 
						 //aggiorno la mia chessBoard
						 LogicGame.chessBoard.setBoard(newChessBoard);

						 return true; //ho fatto lo spostamento
						 
					 }
					 return false;//non posso fare lo spostamento
				 }
			 }
		 }
		throw new Exception();// non dovrebbe mai arrivare qui, perchè esiste una casella con la mia posione
		
		
		 
	 }

	
	
	
	

}
