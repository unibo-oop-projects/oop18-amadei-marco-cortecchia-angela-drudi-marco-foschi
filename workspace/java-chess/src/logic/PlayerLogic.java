package logic;

import java.util.*;

import board.BoardPosition;
import piece.Cell;
import piece.King;
import piece.Piece;
import piece.Rook;
import player.PlayerColor;

public class PlayerLogic implements StrategyPlayerLogic{
	
	private LogicGame gameLogic=null;
	
	public PlayerLogic(LogicGame gameLogic)
	{
		this.gameLogic=gameLogic;
	}
	
	//controlla se i tasti premuti e mandati in input sono corretti
	@Override
	public boolean overBoard(BoardPosition myPosition,BoardPosition nextPosition) {
		/*
		 * PROBLEMA:
		 * Errore nella condizione logica, già sistemato
		 */
		if(nextPosition.getX()>=8 || nextPosition.getY()>=8||myPosition.getX()<0||myPosition.getY()<0)
			return false;
		return true;
		
	}

	//controlla se sono in scacco
	@Override
	public boolean chess(ArrayList<ArrayList<Cell>> boardCopy,PlayerColor myColor) {
		BoardPosition king=isKing(boardCopy,myColor);//mi salvo la posizone del re del colore di cui voglio controllare se sono in scacco

		for(ArrayList<Cell>a:boardCopy) {
			
			for(Cell b:a ) {
				if(b.getPiece().isPresent() && b.getPiece().get().getOwner()!=myColor)
				{
					List<BoardPosition> mosse=b.getPiece().get().getPossibleMoves(gameLogic.chessBoard);
					for (int i=0; i<mosse.size();i++)
					{
						if (mosse.get(i).getX()==king.getX() && mosse.get(i).getY()==king.getY())
							return true;
					}
				}

			}
		}
		/*
		for(Piece piece:gameLogic.pieceDoMove.keySet()) {
			if(gameLogic.pieceDoMove.get(piece).contains(king)) {
				return true;//sotto scacco
			}
		}*/
		return false;// non sono sotto scacco
		
	}

	//se muovo questo pezzo vado in scacco, quindi non posso muoverlo
	@Override
	public boolean ifImoveIamInCheck(BoardPosition myPosition) {
		//la tengo  come salvataggio	
		ArrayList<ArrayList<Cell>>secondBoard=gameLogic.chessBoard.getBoardState();
		//metto nella scacchiera il pezzo che vorrei muovere a null in modo tale da verificare se sarei in scacco in sua assenza. 
		searchCell(gameLogic.chessBoard.getBoardState(),myPosition).setPiece(null);
		if(chess(secondBoard,gameLogic.getCurrentPlayerColor())) {
			gameLogic.chessBoard.setBoard(secondBoard);
			return true;
		}
		gameLogic.chessBoard.setBoard(secondBoard);
		
		return false;
	}

	/*
	 * PROBLEMA:
	 * Se usi getBoardState() sono abbastanza sicuro che ottieni un riferimento alla scacchiera che usiamo
	 * Cio significa che stai fisicamente modificando la scacchiera, questo incasina ogni cosa
	 */
	//se sono sotto scacco faccio un controllo se sposto il mio pezzo nella nuava posizione lo sono ancora
	public boolean check(BoardPosition myPosition,BoardPosition nextPosition,PlayerColor myColor) throws Exception {
		ArrayList<ArrayList<Cell>>boardCopy= gameLogic.chessBoard.copyStateByValue();
		//faccio lo spostamento senza guardare se ci possono essere errori
		searchCell(boardCopy,nextPosition).setPiece(searchCell(boardCopy,myPosition).getPiece());
		searchCell(boardCopy,nextPosition).getPiece().get().setPosition(nextPosition);
		searchCell(boardCopy,myPosition).setPiece(Optional.empty());
		boolean a=chess(boardCopy,myColor);
		
		//gameLogic.chessBoard.setBoard(secondBoard);
		return a;
	}
	
	//mi ritorna la posizione del re del colore che voglio 
	private BoardPosition isKing(ArrayList<ArrayList<Cell>> boardCopy,PlayerColor myPlayerColor) {
		for(ArrayList<Cell>a:boardCopy) {
			
			for(Cell b:a ) {
				if(b.getPiece().isPresent() && b.getPiece().get().getOwner()==myPlayerColor){
					if(b.getPiece().get() instanceof King) {
						return b.getBoardPosition();
					}
				}

			}
		}
		return null;//se mi ritorna null vuole dire Ã¨ sbagliato perchÃ¨ impossibile che non mi trovi il re.
		
		
	}

	@Override
	public boolean myTurn(Cell a) {
		if(gameLogic.getCurrentPlayerColor()==a.getPiece().get().getOwner())
			return true;
		return false;
	}
	 

	/*
	 * Questa funzione controllava se una cella era uguale a se stessa, le ho dato un pò piu di senso
	 */
	 //mi ritorna se Ã¨ occupato da un mio pezzo
	 private boolean isOccupiedByMe(PlayerColor side,Cell cellToCheck) {
		 if(cellToCheck.getPiece().isPresent() && cellToCheck.getPiece().get().getOwner()==side)
			 return true;
		 return false;
					 
	 }
		/*
		 * Come vedi dalle cose commentate, potevi farla molto piu easy
		 */
	 //mi ritorna la cella di quella determinata poosizione
	 public Cell searchCell(ArrayList<ArrayList<Cell>>myBoard,BoardPosition position) {
		 return myBoard.get(position.getX()).get(position.getY());
		/*
		 for(ArrayList<Cell>a:myBoard) {
			 for(Cell b:a) {
				 if(b.getBoardPosition().equals(position))
					 return b;
			 }
		 }
		return null;//non ci arriva mai*/
	 }

		/*
		 * se la chiami ti stampa in console una versione trash a caratteri della scacchiera, molto utile per testing
		 */
	 private void printBoard (ArrayList<ArrayList<Cell>> newChessBoard)
	 {
		 for (int i=0; i<8; i++)
		 {
			 String s="";
			 for (int j=0; j<8; j++)
			 {
				 if (newChessBoard.get(i).get(j).getPiece().isPresent())
						 s+=newChessBoard.get(i).get(j).getPiece().get();
				 else
					 s+="X";
				 s+="\t";
			 }
			 System.out.println(s);
		 }
		 System.out.println(newChessBoard.toString());
	 }
	 
	 //movimento
		/*
		 * PROBLEMA:
		 * Qui è un casino, non funziona nulla, ho corretto 3-4 errori logici ma ancora una marea di errori ci sono
		 */
	 public boolean move(BoardPosition myPosition, BoardPosition nextPosition, boolean checkCanMoveThere) throws Exception {
		 ArrayList<ArrayList<Cell>> newChessBoard=gameLogic.chessBoard.getBoardState();//utilizzo una chessboard secondaria ogni volta come supporot
		 
		 //controllo se sono accettabili i valori presi
		 if(checkCanMoveThere && !overBoard(myPosition,nextPosition)) {
			 System.out.println("Out of bounds!");
			 return false;
		 }
		 
		 //non ha selezionato una pedina da spostare
		 if(!searchCell(newChessBoard,myPosition).getPiece().isPresent()) {
			 System.out.println("non hai selezionato la pedina");
			 return false;
			 
		 }
		 //controllo se Ã¨ il mio turno
		 if(!myTurn(searchCell(newChessBoard,myPosition))) {
			 System.out.println("Not my turn");
			 System.out.println(gameLogic.getCurrentPlayerColor()+" "+searchCell(newChessBoard,myPosition).getPiece().get().getOwner());
			  return false;
		  }		 

		 Cell selectedCell=searchCell(newChessBoard,myPosition);
		 Cell nextCell=searchCell(newChessBoard,nextPosition);

		 //controlllo se posso fare questa mossa

			/*
			 * PROBLEMA
			 * se canCheckMoveThere è falsa evita di fare sto controllo, ma per qualche ragione anche quando non dovrebbe
			 * dice che la consizione è true ed esegue il codice.
			 * Se in partita provi a muovere un cavallo ad esempio finirà in questo caso senza una valida ragione.
			 * Ora ovviamente viene chiamata con checkcanMove = false, quindi la salta a priori
			 */
		 if (checkCanMoveThere)
		 {
			 List<BoardPosition> possibleMoves=selectedCell.getPiece().get().getPossibleMoves(gameLogic.chessBoard);
			 boolean isInsideList=false;
			 for (int i =0; i<possibleMoves.size();i++)
			 {
				 if (possibleMoves.get(i).getX()==nextPosition.getX() && possibleMoves.get(i).getY()==nextPosition.getY())
				 {
					 isInsideList=true;
					 break;
				 }
			 }
			 if(!isInsideList) {
				 System.out.println("non posso fare questa mossa con questo pezzo: "+selectedCell.getPiece().get().getPossibleMoves(gameLogic.chessBoard)+" contains "+nextPosition);
				 return false;
			 }
		 }
		 
		 //controllo se sono in scacco o se muovendo quel pezzo sarei ancora in scacco 
			/*
			 * 'check' non è un nome ideale per un metodo
			 * Ho commentato sta funzione sotto tanto mi auguro che "getpossibleMoves" non mi dia le mosse che contengono scacco!
			 */
		 if(checkCanMoveThere &&  check(myPosition,nextPosition,searchCell(newChessBoard,myPosition).getPiece().get().getOwner())) {
			 System.out.println("Non posso muovermi qui");
			 return false;
		 }
		 //controllo se non Ã¨ ccupato da un mio pezzo

			/*
			 * PROBLEMA:
			 * anche se andasse bene questa roba, con la funzione 'check' la scacchiera viene modificata, e tutto da qui in poi è un casino
			 */
		 if(!isOccupiedByMe(selectedCell.getPiece().get().getOwner(),searchCell(newChessBoard,nextPosition))) {
			 
			 //se Ã¨ presente un pezzo dell avversario lo mangio
			 if(searchCell(newChessBoard,nextPosition).getPiece().isPresent()) {
				 
				 //inserisco il pezzo mangiato nella mia lista di pezzi mangiati
				 gameLogic.eat.add(searchCell(newChessBoard,nextPosition).getPiece().get());
				 
				 //se mangio il pezzo cancello il pezzo dalla lista dei movimenti
					/*
					 * non ho ben capito cosa sia, non è gia vuoto quella lista?
					 */
				 gameLogic.pieceDoMove.remove(searchCell(newChessBoard,nextPosition));
				 
				 //se voglio eliminare il pezzo
				 searchCell(newChessBoard,nextPosition).setPiece(null);						 							 
			 }

				/*
				 * Fixato spostamento effettivo
				 */

			 Piece pezzodaMuovere = gameLogic.chessBoard.getPieceAt(myPosition).get();
			 if(pezzodaMuovere instanceof King )
			 {
				 if (Math.abs(nextPosition.getY()-myPosition.getY())>1)
				 {
					 //STA FACENDO UN ARROCCO/*
					 if (nextPosition.getY()>4)
					 {
						 BoardPosition towerFrom=new BoardPosition(nextPosition.getX(),7);
						 BoardPosition towerTo=new BoardPosition(nextPosition.getX(),5);
						 searchCell(newChessBoard,towerTo).setPiece(searchCell(gameLogic.chessBoard.getBoardState(),towerFrom).getPiece());
						 searchCell(newChessBoard,towerTo).getPiece().get().setPosition(towerTo);
						 searchCell(newChessBoard,towerFrom).setPiece(Optional.empty());
					 }
					 else
					 {
						 BoardPosition towerFrom=new BoardPosition(nextPosition.getX(),0);
						 BoardPosition towerTo=new BoardPosition(nextPosition.getX(),3);
						 searchCell(newChessBoard,towerTo).setPiece(searchCell(gameLogic.chessBoard.getBoardState(),towerFrom).getPiece());
						 searchCell(newChessBoard,towerTo).getPiece().get().setPosition(towerTo);
						 searchCell(newChessBoard,towerFrom).setPiece(Optional.empty());
					 }
						 
				 }
			 }
			 
			 //campio posizione del pezzo --> movimento effettivo
			 searchCell(newChessBoard,nextPosition).setPiece(searchCell(gameLogic.chessBoard.getBoardState(),myPosition).getPiece());
			 searchCell(newChessBoard,nextPosition).getPiece().get().setPosition(nextPosition);
			 searchCell(newChessBoard,myPosition).setPiece(Optional.empty());
			 
			 Piece pezzoMosso = gameLogic.chessBoard.getPieceAt(nextPosition).get();
			 if (pezzoMosso instanceof Rook)
				 ((Rook) pezzoMosso).markIsFirst();
			 if(pezzoMosso instanceof King )
				 ((King) pezzoMosso).markIsFirst();
			 
			 //printBoard(newChessBoard);
			 
			 //aggiorno la mia chessBoard
				/*
				 * PROBLEMA:
				 * Dopo lo spostamento ( che tanto è gia fatto a sto punto dalla funzione 'check' che invece di lavorare
				 * su una copia della scacchiera lavora sul RIFERIMENTO) bisogna assolutamente aggiornare anche la nuova boardPosition delle pedine mosse.
				 * EDIT:
				 * Tanto quella funzione eran in piu perchè gia getpossibleMoves fa quel controllo, quindi commentandola si salva sta roba
				 */
			 gameLogic.chessBoard.setBoard(newChessBoard);

			 return true; //ho fatto lo spostamento
			 
		 }
		 return false;//non posso fare lo spostamento		
		 
	 }

}