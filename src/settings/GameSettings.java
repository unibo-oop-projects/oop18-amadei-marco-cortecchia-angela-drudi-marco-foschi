package settings;

public interface GameSettings {
	
	/**
	 * 
	 * @author Angela Cortecchia
	 *
	 */

	//methods to set the game difficulty
	enum Difficulty{
		EASY,
		MEDIUM,
		HARD;
	}
	
	Difficulty setDifficulty();
	
	//methods to set the game mode
	public enum GameMode {
		STANDARD
	}
	
	GameMode setGameMode();
	
	enum Players{
		ONEVSONE,
		ONEVSAI,
		AIVSAI,
		FOURPLAYERS
	}
	
	Players setPlayers();
	
	//TODO THIS ENUM SHOULD BE AN ARRAY(?)
	enum BoardColors{
		WHITE,
		BLACK,
		BLUE,
		YELLOW,
		ORANGE,
		RED,
		LIGHTBLUE,
		PINK;
	}
	
	BoardColors setColor();
	
	public enum GameTime {
		DISABLED,
		MAX10SECONDS,
		MAX30SECONDS,
		MAX2MINUTES,
		MAX5MINUTES,
		MAX10MINUTES,
	}
	
	GameTime setGameTime();
	
	public enum PiecesSkin {
		STANDARD,
		CORVOSTUDIO
	}
	
	PiecesSkin setPieceSkin();
}
