package logic;

import java.net.MalformedURLException;
import java.util.concurrent.TimeUnit;

import javax.swing.Timer;

import ai.exceptions.StockfishInitException;
import settings.MatchSettings.GameTime;

public class Time implements Runnable {
	
	private int maxTime;
	private int currentTime=0;
	Thread thread;
	LogicGame logic;
	private boolean ignoreChangeRounder=false;
	
	public Time(GameTime time,LogicGame logic) {
		
		switch (time) {
		case disabled:
			maxTime=0;
			break;

		case max10Seconds:
			maxTime=10;
			break;
			
		case max30Sedonds:
			maxTime=30;
			break;
			
		case max2Minutes:
			maxTime=120;
			break;
			
		case max5Minutes :
			maxTime=300;
			break;
			
		case max10Minutes:
			maxTime=600;
			break;	
		
		}
		thread= Thread.currentThread();
		this.logic=logic;
	}
	

	/*
	public void stop() {
		currentTime=0;		
	}*/
	
	public void setIgnoreTimer() {
		this.ignoreChangeRounder=true;
	}
	public void restart() {
		currentTime=0;
		thread.start();
	}
	//ritorna true se è in run
	public boolean isRunning() {
		return thread.isAlive();				
	}
	
		
	public int getMaxTimer() {
		return this.maxTime;
	}

	public int getCurrentTime() {
		return currentTime;
	}
	
	public int getTimeInversed() {
		return maxTime-getCurrentTime();
	}
	
	public boolean isActive()
	{
		return maxTime>0;
	}
	
	@Override
	public void run() {
		if (isActive())
		{
			try {
				
				for(int i=0;i<maxTime;i++) {
					//mi sleepa per un secodno
					currentTime++;
					Thread.sleep(1000);
					if(this.ignoreChangeRounder)
						break;
					else
						System.out.println("Remaining time: "+getTimeInversed());
				}
				if(!this.ignoreChangeRounder){
					logic.changeRounders();//cambio forzatamente 
					logic.startTurn();
				}
				//restart();//faccio partire
			} catch (InterruptedException | MalformedURLException | StockfishInitException e) {
				
				e.printStackTrace();
			}
		}					
	}
	
}
