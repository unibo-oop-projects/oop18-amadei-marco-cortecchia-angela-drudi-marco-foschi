package board;


public class BoardPosition {

	private int x;
	private int y;
	
	public BoardPosition(final int x, final int y) {
		this.x = x;
		this.y = y;
	}
	
	public BoardPosition (Character column, Integer row) {
		 this.x = row.intValue() - 1;
		 this.y = column.charValue() - 'a';	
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
