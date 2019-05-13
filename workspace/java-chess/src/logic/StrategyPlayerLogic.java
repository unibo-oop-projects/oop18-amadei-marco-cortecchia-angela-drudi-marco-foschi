package logic;

import java.awt.List;

import board.BoardPosition;

public interface StrategyPlayerLogic {
	
	void doMove(BoardPosition myPosition,BoardPosition nextPosition);//voglio spostarmi
	
	boolean chess();//se sono sotto scacco
	
	boolean overBoard(BoardPosition nextPosition);/*se con la mossa che voglio fare vado fuori scacchiera*/
	
	boolean myTurn();// controllo se è il mio turno
	
	//controllo se sposto sposto questo pezzo sono sotto scacco
	boolean ifImoveIamInCheck(BoardPosition myPosition,BoardPosition previewNewPosition);
		
	//List<Piece> getEating();//ritorna la lista di pezzi mangiati
	
}
