package board;


public class BoardPosition {

	private int x;
	private int y;
	
	public BoardPosition(final int x, final int y) {
		isValidPositions(x,y);
		this.x = x;
		this.y = y;
		
	}
	
	public BoardPosition (String column, Integer row) {

		this(row.intValue() - 1, column.charAt(0) - 'a');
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
		//la scacchiera è al max un quadrato 26*26 (da 0 a 25)
		return (x<=25 && y<=25) && (0<x && 0<y);
	}
	

}
