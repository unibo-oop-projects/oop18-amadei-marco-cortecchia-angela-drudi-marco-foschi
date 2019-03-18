package ciao;

public class PlayerLogic implements Runnable {
	
	
	private boolean win=false;
	private int nplayers;//numero giocatore (1/2)per chi parte prima
	
	//costruttore
	public PlayerLogic(int nplayer) {
		this.nplayers=nplayer;
	}

	@Override
	public void run() {
		// TODO Auto-generated method stub
		
		
	}
	//mossa singola di ogni giocatore
	public synchronized void Move() throws InterruptedException {
		//finchè non è il mio turno rimango in attesa
		if(nplayers==LogicGame.player) {
			wait();
		}
		
		//è il mio turno quindi faccio la mossa
		System.out.println("faccio la mia mossa e non so come");
		
		
		//controllo se ho vinto
		if(win)
		{
			System.out.println("Io sono il giocatore:  "+nplayers+ " e ho vinto");
			//faccio finire tutto
			System.exit(0);
		}
		
		//cambio il turno perchè ho gia fatto la mia mossa
		if(LogicGame.player==1) {
			LogicGame.player=2;
		}
		else {
			LogicGame.player=1;
		}
		
		//sveglio l'altro giocatore
		notify();
		
		//mi metto in pausa
		wait();
		
		
		
	}

}
