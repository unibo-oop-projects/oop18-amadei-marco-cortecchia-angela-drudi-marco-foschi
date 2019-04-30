package settings;

public interface GlobalSettings {

	enum CurrentLanguage{
		ITALIAN,
		ENGLISH,
		GERMAN,
		SPANISH,
		FRENCH;
	}

	CurrentLanguage setLanguage();
	
	String setPlayerName(String username);
	
	enum PieceSet{ //customizza le pedine in base al set scelto??
		BISHOP,
		KNIGHT,
		KING,
		QUEEN,
		ROOK,
		PAWN;
	}

	boolean hintsEnabled(boolean enable);
	
	boolean soundsEnabled();
	
	boolean timeEnabled(boolean enable);
	
	boolean showHistory(boolean enable);
	
	void setBoardDimension(int width, int height);
}
