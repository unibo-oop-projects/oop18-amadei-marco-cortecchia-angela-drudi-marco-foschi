package logic;

import java.awt.List;
import java.util.ArrayList;
import java.util.Optional;

import board.BoardPosition;
import piece.Cell;
import piece.Piece;
import player.PlayerColor;

public class PlayerLogic implements StrategyPlayerLogic{
	

	
	@Override
	public boolean overBoard(BoardPosition nextPosition) {
		// TODO Auto-generated method stub
		if(nextPosition.getX()<7 && nextPosition.getY()<7)
			return true;
		return false;
		
	}

	@Override
	public boolean myTurn(Cell a) {
		if(LogicGame.currentPlayer==a.getPiece().get().getOwner())
			return true;
		return false;
	}


	
	//se muovo questo pezzo vado in scacco, quindi non posso muoverlo
	@Override
	public boolean ifImoveIamInCheck(BoardPosition myPosition, BoardPosition previewNewPosition) {
		// TODO Auto-generated method stub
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
	 public Cell searchCell(BoardPosition position) {
		 for(ArrayList<Cell>a:LogicGame.chessBoard.getBoard()) {
			 for(Cell b:a) {
				 if(b.getBoardPosition().equals(position))
					 return b;
			 }
		 }
		return null;//non ci arriva mai
	 }
	 //movimento
	 public boolean move(BoardPosition myPosition, BoardPosition nextPosition) throws Exception {
		 ArrayList<ArrayList<Cell>> newChessBoard=LogicGame.chessBoard.getBoard();//utilizzo una chessboard secondaria ogni volta come supporot
		 
		 //controllo se sono accettabili i valori presi
		 if(!overBoard(myPosition)) {////////////////////////// da rivedere perchè scritto male e sbagliato
			 return false;
		 }
		 
		 //non ha selezionato una pedina da spostare
		 if(!searchCell(myPosition).getPiece().isPresent()) {
			 System.out.println("non hai selezionato la pedina");
			 return false;
			 
		 }
		 
		 if(!myTurn(searchCell(myPosition))) {
			  return false;
		  }
		 
		 
		 
		 for(ArrayList<Cell> a:newChessBoard) {
			 for(Cell b:a) {
				 if(b.getBoardPosition().equals(myPosition)) {
					 //controllo se non è ccupato da un mio pezzo
					 if(!occupation(b,searchCell(nextPosition))) {
						 //se è presente un pezzo dell avversario lo mangio
						 if(searchCell(nextPosition).getPiece().isPresent()) {
							 //inserisco il pezzo mangiato nella mia lista di pezzi mangiati
							 LogicGame.eat.add(searchCell(nextPosition).getPiece().get());
							 //se voglio eliminare il pezzo
							 searchCell(nextPosition).setPiece(null);		
							 
						 }
						 
						 if(!b.getPiece().get().getPossibleMoves(LogicGame.chessBoard, myPosition).contains(nextPosition)) {
							 System.out.println("non posso fare questa mossa con questo pezzo");
							 return false;
						 }
						 
						 //campio posizione del pezzo --> movimento effettivo
						 b.getPiece().get().setPosition(nextPosition);
						 
						 System.out.println("Sono riuscito a fare lo spostamento");
						 return true;//ho fatto lo spostamento
						 
					 }
					 return false;//non posso fare lo spostamento
				 }
			 }
		 }
		throw new Exception();// non dovrebbe mai arrivare qui, perchè esiste una casella con la mia posione
		
		
		 
	 }

	@Override
	public boolean chess() {
		// TODO Auto-generated method stub
		return false;
	}

}
