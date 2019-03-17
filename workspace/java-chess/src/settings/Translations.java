package settings;


public class Translations {
	
	public enum Language
	{
		ITALIAN,
		ENGLISH,
		GERMAN,
		SPANISH,
		FRENCH;
	}

	public static Language language= null;
	
	public static void setlanguage(Language lang) {
		language = lang;
		System.out.println("Mandare evento da qui per aggiornare scritte gia esistenti nella nuova lingua");
		//Triggera evento
	}


	public static String textCheckMate() {
		switch(language) {
		case ITALIAN:
			return "Scacco matto!";
		case ENGLISH:
			return "Checkmate!";
		case GERMAN:
			return "Schachmatt!";
		case SPANISH:
			return "Jaque mate!";
		case FRENCH:
			return "Éches et matt!";
		default:
			throw new IllegalStateException();
		}
	}

	
	public static String textSettings() {
		switch(language) {
		case ITALIAN:
			return "Impostazioni";
		case ENGLISH:
			return "Settings";
		case GERMAN:
			return "Einstellungen";
		case SPANISH:
			return "Configuración";
		case FRENCH:
			return "Paramètres";
		default:
			throw new IllegalStateException();
		}
	}

	
	public static String textBishop() {
		switch(language) {
		case ITALIAN:
			return "Alfiere";
		case ENGLISH:
			return "Bishop";
		case GERMAN:
			return "Läufer";
		case SPANISH:
			return "Perón";
		case FRENCH:
			return "Pion";
		default:
			throw new IllegalStateException();
		}
	}

	
	public static String textKing() {
		switch(language) {
		case ITALIAN:
			return "Re";
		case ENGLISH:
			return "King";
		case GERMAN:
			return "";
		case SPANISH:
			return "";
		case FRENCH:
			return "";
		default:
			throw new IllegalStateException();
		}
	}

	
	public static String textQueen() {
		switch(language) {
		case ITALIAN:
			return "Regina";
		case ENGLISH:
			return "Queen";
		case GERMAN:
			return "";
		case SPANISH:
			return "";
		case FRENCH:
			return "";
		default:
			throw new IllegalStateException();
		}
	}

	
	public static String textKnight() {
		switch(language) {
		case ITALIAN:
			return "";
		case ENGLISH:
			return "";
		case GERMAN:
			return "";
		case SPANISH:
			return "";
		case FRENCH:
			return "";
		default:
			throw new IllegalStateException();
		}
	}

	
	public static String textRook() {
		switch(language) {
		case ITALIAN:
			return "";
		case ENGLISH:
			return "";
		case GERMAN:
			return "";
		case SPANISH:
			return "";
		case FRENCH:
			return "";
		default:
			throw new IllegalStateException();
		}
	}

	
	public static String textPawn() {
		switch(language) {
		case ITALIAN:
			return "";
		case ENGLISH:
			return "";
		case GERMAN:
			return "";
		case SPANISH:
			return "";
		case FRENCH:
			return "";
		default:
			throw new IllegalStateException();
		}
	}

	
	public static String textChess() {
		switch(language) {
		case ITALIAN:
			return "";
		case ENGLISH:
			return "";
		case GERMAN:
			return "";
		case SPANISH:
			return "";
		case FRENCH:
			return "";
		default:
			throw new IllegalStateException();
		}
	}

	
	public static String textPlayer() {
		switch(language) {
		case ITALIAN:
			return "";
		case ENGLISH:
			return "";
		case GERMAN:
			return "";
		case SPANISH:
			return "";
		case FRENCH:
			return "";
		default:
			throw new IllegalStateException();
		}
	}

	
	public static String textHelp() {
		switch(language) {
		case ITALIAN:
			return "";
		case ENGLISH:
			return "";
		case GERMAN:
			return "";
		case SPANISH:
			return "";
		case FRENCH:
			return "";
		default:
			throw new IllegalStateException();
		}
	}

	
	public static String textCustomize() {
		switch(language) {
		case ITALIAN:
			return "";
		case ENGLISH:
			return "";
		case GERMAN:
			return "";
		case SPANISH:
			return "";
		case FRENCH:
			return "";
		default:
			throw new IllegalStateException();
		}
	}

	
	public static String textHint() {
		switch(language) {
		case ITALIAN:
			return "";
		case ENGLISH:
			return "";
		case GERMAN:
			return "";
		case SPANISH:
			return "";
		case FRENCH:
			return "";
		default:
			throw new IllegalStateException();
		}
	}

	
	public static String textDifficulty() {
		switch(language) {
		case ITALIAN:
			return "";
		case ENGLISH:
			return "";
		case GERMAN:
			return "";
		case SPANISH:
			return "";
		case FRENCH:
			return "";
		default:
			throw new IllegalStateException();
		}
	}

	
	public static String textRematch() {
		switch(language) {
		case ITALIAN:
			return "";
		case ENGLISH:
			return "";
		case GERMAN:
			return "";
		case SPANISH:
			return "";
		case FRENCH:
			return "";
		default:
			throw new IllegalStateException();
		}
	}

	
	public static String textPlayAgain() {
		switch(language) {
		case ITALIAN:
			return "";
		case ENGLISH:
			return "";
		case GERMAN:
			return "";
		case SPANISH:
			return "";
		case FRENCH:
			return "";
		default:
			throw new IllegalStateException();
		}
	}

	
	public static String textStatistics() {
		switch(language) {
		case ITALIAN:
			return "";
		case ENGLISH:
			return "";
		case GERMAN:
			return "";
		case SPANISH:
			return "";
		case FRENCH:
			return "";
		default:
			throw new IllegalStateException();
		}
	}

	
	public static String textHistory() {
		switch(language) {
		case ITALIAN:
			return "";
		case ENGLISH:
			return "";
		case GERMAN:
			return "";
		case SPANISH:
			return "";
		case FRENCH:
			return "";
		default:
			throw new IllegalStateException();
		}
	}

	
	public static String textPause() {
		switch(language) {
		case ITALIAN:
			return "";
		case ENGLISH:
			return "";
		case GERMAN:
			return "";
		case SPANISH:
			return "";
		case FRENCH:
			return "";
		default:
			throw new IllegalStateException();
		}
	}


	public static String textPlay() {
		switch(language) {
		case ITALIAN:
			return "";
		case ENGLISH:
			return "";
		case GERMAN:
			return "";
		case SPANISH:
			return "";
		case FRENCH:
			return "";
		default:
			throw new IllegalStateException();
		}
	}


	public static String textRestart() {
		switch(language) {
		case ITALIAN:
			return "";
		case ENGLISH:
			return "";
		case GERMAN:
			return "";
		case SPANISH:
			return "";
		case FRENCH:
			return "";
		default:
			throw new IllegalStateException();
		}
	}


	public static String textWin() {
		switch(language) {
		case ITALIAN:
			return "";
		case ENGLISH:
			return "";
		case GERMAN:
			return "";
		case SPANISH:
			return "";
		case FRENCH:
			return "";
		default:
			throw new IllegalStateException();
		}
	}


	public static String textLose() {
		switch(language) {
		case ITALIAN:
			return "";
		case ENGLISH:
			return "";
		case GERMAN:
			return "";
		case SPANISH:
			return "";
		case FRENCH:
			return "";
		default:
			throw new IllegalStateException();
		}
	}


	public static String textPoints() {
		switch(language) {
		case ITALIAN:
			return "";
		case ENGLISH:
			return "";
		case GERMAN:
			return "";
		case SPANISH:
			return "";
		case FRENCH:
			return "";
		default:
			throw new IllegalStateException();
		}
	}

	public static String textScore() {
		switch(language) {
		case ITALIAN:
			return "";
		case ENGLISH:
			return "";
		case GERMAN:
			return "";
		case SPANISH:
			return "";
		case FRENCH:
			return "";
		default:
			throw new IllegalStateException();
		}
	}


	public static String textRank() {
		switch(language) {
		case ITALIAN:
			return "";
		case ENGLISH:
			return "";
		case GERMAN:
			return "";
		case SPANISH:
			return "";
		case FRENCH:
			return "";
		default:
			throw new IllegalStateException();
		}
	}


	public static String textBoard() {
		switch(language) {
		case ITALIAN:
			return "";
		case ENGLISH:
			return "";
		case GERMAN:
			return "";
		case SPANISH:
			return "";
		case FRENCH:
			return "";
		default:
			throw new IllegalStateException();
		}
	}
	
}
