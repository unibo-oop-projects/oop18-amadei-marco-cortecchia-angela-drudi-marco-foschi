package settings;
/**
 * 
 * @author Angela Cortecchia
 *
 */
public interface GlobalSettings {

	enum CurrentLanguage{
		ITALIAN,
		ENGLISH,
		GERMAN,
		SPANISH,
		FRENCH;
	}
	
	CurrentLanguage setLanguage();
	
	enum Difficulty{
		EASY,
		MEDIUM,
		HARD;
	}
	
	Difficulty setDifficulty();
	
	boolean hintsEnabled(boolean enable);
	
	enum PieceSet{ //customizza le pedine in base al set scelto??
		BISHOP,
		KNIGHT,
		KING,
		QUEEN,
		ROOK,
		PAWN;
	}
	
	//boolean soundsEnabled();
	
	String setPlayerName(String username);
	
	enum Mode{
		ONEVSONE,
		FOURPLAYERS
	}
	
	Mode setGameMode();
	
	enum Colors{
		WHITE,
		BLACK,
		BLUE,
		YELLOW,
		ORANGE,
		RED,
		LIGHTBLUE,
		PINK;
	}
	
	Colors setColor();
	
	
	//boolean timeEnabled(boolean enable);

	boolean showHistory(boolean enable);

	boolean soundsEnabled(boolean enable);
}