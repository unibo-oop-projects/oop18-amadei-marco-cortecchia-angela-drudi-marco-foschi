package ciao;

import java.util.ArrayList;
import java.util.List;

public class LogicGame {
	
	int numberplayer;//numero i giocatori con cui voglio fare la partita(2,3,4,5,6 ecc)
	static int copynumberPlayer;
	static int player=1;//suppongo di partire sempre dal primo --> verrà cambiato dopo 
	
	public LogicGame(int numeroGiocatoriRichiesti) {
		
		if (numeroGiocatoriRichiesti==1) {
			
			//mi deve dare un eccezione perchè non si puo <vere solo un giocatore 
			System.out.println("Error, min 2");
			throw new IllegalArgumentException();
		}
		this.numberplayer=numeroGiocatoriRichiesti;
		copynumberPlayer=numberplayer;
	}
	
	
	public void start() {
		
		
		//il gioco consiste in thread che si passano la mutliesclusione equando la ricevono fanno la loro mossa
		
		List<PlayerLogic>list=new ArrayList<>();
		
		for(int i=1;i<numberplayer;i++) {
			//creo un trhead del giocatore per ogni giocatore  
			list.add(new PlayerLogic(i));
			
			
		}		
		//facio partire tutti i thread
		list.forEach(e->{
			e.run();
		});
		
	}
	
	
}
