package ciao;

public class PlayerLogic implements Runnable {
	
	
	private boolean win=false;
	private int nplayers;//numero giocatore (1/2)per chi parte prima
	
	
	public PlayerLogic(int nplayer) {
		this.nplayers=nplayer;
	}

	@Override
	public void run() {				
		try {
			Move();
		} catch (InterruptedException e) {
			
			e.printStackTrace();
		}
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
		change();
		System.out.println("ho fatto la mia mossa e sono il giocatore numero"+nplayers);
		
		
		//sveglio tutti i giocatori
		notifyAll();
		
		
		//mi metto in pausa
		wait();
		
		
		
	}
	
	//serve per  ambiare turno
	private void change() {
		if(LogicGame.player==LogicGame.copynumberPlayer) {
			LogicGame.player=1;
		}
		
		//giocatore successivo
		LogicGame.player++;
		
	}
	

}
