package Menu;
/**
 * 
 * @author Angela Cortecchia
 *
 */
public class MainMenuImpl implements MainMenu {

	public boolean game;
	@Override
	public boolean newGame(final boolean newgame) {
		return this.game = newgame;
	}

	public static void main(String[] args) {
		
		//new GUI();
	}
}
