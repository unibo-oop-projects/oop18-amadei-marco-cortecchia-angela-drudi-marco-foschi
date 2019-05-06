package logic;

import java.awt.List;

import board.BoardPosition;
import piece.Cell;

public interface StrategyPlayerLogic {
	
	
	
	boolean chess();//se sono sotto scacco
	
	boolean overBoard(BoardPosition myPosition,BoardPosition nextPosition);/*se con la mossa che voglio fare vado fuori scacchiera*/
	
	boolean myTurn(Cell myCell);// controllo se è il mio turno
	
	//controllo se sposto sposto questo pezzo sono sotto scacco
	boolean ifImoveIamInCheck(BoardPosition myPosition,BoardPosition previewNewPosition);
		
	//List<Piece> getEating();//ritorna la lista di pezzi mangiati
	
}
