package settings;

public class LanguageImpl implements Language{
	
	public Lang currentLanguage;
	
	public Lang languageConstr(final Lang lang) {
		return currentLanguage = lang;
	}
	
	public void setCurrentLanguage(Lang lang) {
		currentLanguage = lang;
	}
	
	public String textCheckMate() {
		switch(currentLanguage) {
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

	@Override
	public String textSettings() {
		switch(currentLanguage) {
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

	@Override
	public String textBishop() {
		switch(currentLanguage) {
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

	@Override
	public String textKing() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Re";
		case ENGLISH:
			return "King";
		case GERMAN:
			return "König";
		case SPANISH:
			return "Rey";
		case FRENCH:
			return "Roi";
		default:
			throw new IllegalStateException();
		}
	}

	@Override
	public String textQueen() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Regina";
		case ENGLISH:
			return "Queen";
		case GERMAN:
			return "Dame";
		case SPANISH:
			return "Reina";
		case FRENCH:
			return "Dame";
		default:
			throw new IllegalStateException();
		}
	}

	@Override
	public String textKnight() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Cavallo";
		case ENGLISH:
			return "Knight";
		case GERMAN:
			return "Läufer";
		case SPANISH:
			return "Alfil";
		case FRENCH:
			return "Fou";
		default:
			throw new IllegalStateException();
		}
	}

	@Override
	public String textRook() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Torre";
		case ENGLISH:
			return "Rook";
		case GERMAN:
			return "Turm";
		case SPANISH:
			return "Torre";
		case FRENCH:
			return "Tour";
		default:
			throw new IllegalStateException();
		}
	}

	@Override
	public String textPawn() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Pedone";
		case ENGLISH:
			return "Pawn";
		case GERMAN:
			return "Bauer";
		case SPANISH:
			return "Perón";
		case FRENCH:
			return "Pion";
		default:
			throw new IllegalStateException();
		}
	}

	@Override
	public String textChess() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Scacchi";
		case ENGLISH:
			return "Chess";
		case GERMAN:
			return "Schach";
		case SPANISH:
			return "Ajedrez";
		case FRENCH:
			return "Èchecs";
		default:
			throw new IllegalStateException();
		}
	}

	@Override
	public String textPlayer() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Giocatore";
		case ENGLISH:
			return "Player";
		case GERMAN:
			return "Spieler";
		case SPANISH:
			return "Jugador";
		case FRENCH:
			return "Joueur";
		default:
			throw new IllegalStateException();
		}
	}

	@Override
	public String textHelp() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Aiuto";
		case ENGLISH:
			return "Help";
		case GERMAN:
			return "Hilfe";
		case SPANISH:
			return "Ayuda";
		case FRENCH:
			return "Aide";
		default:
			throw new IllegalStateException();
		}
	}

	@Override
	public String textCustomize() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Personalizzazione";
		case ENGLISH:
			return "Customize";
		case GERMAN:
			return "Personalizieren";
		case SPANISH:
			return "Personalizar";
		case FRENCH:
			return "Personnaliser";
		default:
			throw new IllegalStateException();
		}
	}

	@Override
	public String textHint() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Suggerimento";
		case ENGLISH:
			return "Hint";
		case GERMAN:
			return "Tipp";
		case SPANISH:
			return "Pista";
		case FRENCH:
			return "Conseil";
		default:
			throw new IllegalStateException();
		}
	}

	@Override
	public String textDifficulty() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Difficoltà";
		case ENGLISH:
			return "Difficulty";
		case GERMAN:
			return "Schwierigkeit";
		case SPANISH:
			return "Difficultad";
		case FRENCH:
			return "Difficultté";
		default:
			throw new IllegalStateException();
		}
	}

	@Override
	public String textRematch() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Rivincita";
		case ENGLISH:
			return "Rematch";
		case GERMAN:
			return "Revanche";
		case SPANISH:
			return "Revancha";
		case FRENCH:
			return "Rache";
		default:
			throw new IllegalStateException();
		}
	}

	@Override
	public String textNewGame() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Nuova partita";
		case ENGLISH:
			return "New game";
		case GERMAN:
			return "Neue Schachspiel";
		case SPANISH:
			return "Nueva partida";
		case FRENCH:
			return "Nouveau jeu";
		default:
			throw new IllegalStateException();
		}
	}

//	@Override
//	public String textStatistics() {
//		switch(currentLanguage) {
//		case ITALIAN:
//			return "Statistiche";
//		case ENGLISH:
//			return "";
//		case GERMAN:
//			return "";
//		case SPANISH:
//			return "";
//		case FRENCH:
//			return "";
//		default:
//			throw new IllegalStateException();
//		}
//	}

	@Override
	public String textHistory() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Storico partite";
		case ENGLISH:
			return "History";
		case GERMAN:
			return "Historiker-Spiele";
		case SPANISH:
			return "Históricos partidos";
		case FRENCH:
			return "Match historiques";
		default:
			throw new IllegalStateException();
		}
	}

	@Override
	public String textPause() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Pausa";
		case ENGLISH:
			return "Pause";
		case GERMAN:
			return "Pause";
		case SPANISH:
			return "Pausa";
		case FRENCH:
			return "Pause";
		default:
			throw new IllegalStateException();
		}
	}

	@Override
	public String textPlay() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Riprendi";
		case ENGLISH:
			return "Play";
		case GERMAN:
			return "Wiederaufnehmen";
		case SPANISH:
			return "Reprender";
		case FRENCH:
			return "Reprenez";
		default:
			throw new IllegalStateException();
		}
	}

	@Override
	public String textRestart() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Ricomincia";
		case ENGLISH:
			return "Restart";
		case GERMAN:
			return "Wiederanfangen";
		case SPANISH:
			return "Reinicio";
		case FRENCH:
			return "Recomence";
		default:
			throw new IllegalStateException();
		}
	}

	@Override
	public String textWin() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Hai vinto";
		case ENGLISH:
			return "You won";
		case GERMAN:
			return "Du hast gewonnen";
		case SPANISH:
			return "Tú has ganado";
		case FRENCH:
			return "Tu as gagné";
		default:
			throw new IllegalStateException();
		}
	}

	@Override
	public String textLose() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Hai perso";
		case ENGLISH:
			return "You lost";
		case GERMAN:
			return "Du hast verloren";
		case SPANISH:
			return "Tú has perdido";
		case FRENCH:
			return "Tu as perdú";
		default:
			throw new IllegalStateException();
		}
	}

	@Override
	public String textPoints() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Punti";
		case ENGLISH:
			return "Points";
		case GERMAN:
			return "Punkte";
		case SPANISH:
			return "Puntos";
		case FRENCH:
			return "Pois";
		default:
			throw new IllegalStateException();
		}
	}

	@Override
	public String textScore() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Punteggio";
		case ENGLISH:
			return "Score";
		case GERMAN:
			return "Spielstände";
		case SPANISH:
			return "Marcador";
		case FRENCH:
			return "Score";
		default:
			throw new IllegalStateException();
		}
	}

	@Override
	public String textRank() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Classifica";
		case ENGLISH:
			return "Ranking";
		case GERMAN:
			return "Rangliste";
		case SPANISH:
			return "Clasificación";
		case FRENCH:
			return "Classement";
		default:
			throw new IllegalStateException();
		}
	}

	public String textBoard() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Scacchiera";
		case ENGLISH:
			return "Board";
		case GERMAN:
			return "Schachbrett";
		case SPANISH:
			return "Tablero";
		case FRENCH:
			return "Échiquier";
		default:
			throw new IllegalStateException();
		}
	}

	@Override
	public String textInsertName() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Inserisci il tuo nome";
		case ENGLISH:
			return "Write your name";
		case GERMAN:
			return "Screib deinen Namen";
		case SPANISH:
			return "Escribe tu nombre";
		case FRENCH:
			return "Écrivez votre nom";
		default:
			throw new IllegalStateException();
		}
	}

	@Override
	public String textLanguage() {
		switch(currentLanguage) {
		case ITALIAN:
			return "Scegli la lingua";
		case ENGLISH:
			return "Choose the language";
		case GERMAN:
			return "Wählen Sie die Sprache";
		case SPANISH:
			return "Elija el idioma";
		case FRENCH:
			return "Choix de la langue";
		default:
			throw new IllegalStateException();
		} 
	}
}