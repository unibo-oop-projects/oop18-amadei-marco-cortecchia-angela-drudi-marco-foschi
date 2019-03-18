package board;

public class BoardPosition {

	private int x;
	private int y;
	
	public BoardPosition(final int x, final int y) {
		this.x = x;
		this.y = y;
	}

	public int getX() {
		return x;
	}

	public int getY() {
		return y;
	}

	public void setPosition(int x, int y) {
		this.x = x;
		this.y = y;
	}
	
	//Da implementare
	private boolean isValidPositions(int x, int y) {
		return false;
	}
}
