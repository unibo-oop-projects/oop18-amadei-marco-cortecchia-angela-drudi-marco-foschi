package board;


public class BoardPosition {

	private int x;
	private int y;
	
	public BoardPosition(final int x, final int y) {
		this.x = x;
		this.y = y;
		
	}
	
	public BoardPosition (String column, Integer row) {
		this.x = row.intValue() - 1;
		 this.y = Character.valueOf(column.charAt(0)) - 'a';	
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
	
	public boolean isValidClassicBoardPositions() {
		if(this.x >= 0 && this.x <= 7) {
			if(this.y >= 0 && this.y <= 7)
				return true;
			else
				return false;
		}
		else
			return false;
	}
}
