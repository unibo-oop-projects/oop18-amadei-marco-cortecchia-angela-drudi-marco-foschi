package logic;

import java.awt.List;
import java.util.ArrayList;

import board.BoardPosition;

public class PlayerLogic implements StrategyPlayerLogic{
	
	
	private int score;
	private int nplayers;//numero giocatore (1/2)per chi parte prima
	boolean personality;//variabile che mi dice se io sono un tuente vero o il pc
	
	//List<Piece>listPiece=new ArrayList<>(); lista di pezzi che ha ogi giocatore
	
	//List<Piece>eatingPieces=new ArrayList<>();pezzi mangiati da questo giocatore
	

	
	public PlayerLogic(int nplayer,boolean personality) {
		this.nplayers=nplayer;
		this.personality=personality;
		//creo tutti i miei pezzi nella scacchiera
		
	}

	@Override
	public boolean chess() {
		// TODO Auto-generated method stub
		return false;
	}


	@Override
	public boolean overBoard(BoardPosition nextPosition) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean myTurn() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void doMove(BoardPosition myPosition, BoardPosition nextPosition) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean ifImoveIamInCheck(BoardPosition myPosition, BoardPosition previewNewPosition) {
		// TODO Auto-generated method stub
		return false;
	}



}
