package logic;

import java.util.ArrayList;
import java.util.List;

import player.PlayerColor;

public class LogicGame implements StrategyLogicGame{
	
	int numberplayer;//numero i giocatori con cui voglio fare la partita(2,3,4,5,6 ecc
	public static PlayerColor currentPlayer;//a che giocatore tocca
	public List<PlayerLogic>list=new ArrayList<>();//lista di giocatori
	
	public LogicGame(int numeroGiocatoriRichiesti) {
		
		if (numeroGiocatoriRichiesti<=1) {
			
			//mi deve dare un eccezione perchè non si puo <vere solo un giocatore 
			System.out.println("Error, min 2");
			throw new IllegalArgumentException();
		}
		this.numberplayer=numeroGiocatoriRichiesti;
		
		
		
	}

	@Override
	public boolean chess() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void changeRounders() {
		// TODO Auto-generated method stub
		
	}

	

	@Override
	public boolean checkMate() {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public void getRounder() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public PlayerColor win() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void populationChessBoard() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public int getScore() {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void move() {
		// TODO Auto-generated method stub
		
	}
	
	
	
	
}
