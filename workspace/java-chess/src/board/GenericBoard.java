package board;


import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import piece.Bishop;
import piece.Cell;
import piece.King;
import piece.Knight;
import piece.Piece;
import piece.Queen;
import piece.Rook;
import player.PlayerColor;

public class GenericBoard implements Board{
	
	private Integer numColumns;
	private Integer numRows;
	private ArrayList<ArrayList<Cell>> boardState;
	int movesDone = 0;

	//colonne = lettere
	//righe = numm
	// i bianche partono da a1
	//con 1 .get(num) prendo la riga a quell indice
	//costruttore per la classica 8x8

	public GenericBoard( ArrayList<ArrayList<Cell>> board ) {
		this.boardState = board;
		this.setColumnsAndRows();
	}
	
	
	/**
	 * ritorna un pezzo alla posizione chiesta
	 */
	public Optional<Piece> getPieceAt(BoardPosition bp) {
		ArrayList<Cell> row = this.boardState.get(bp.getX());
		Optional<Piece> op = row.get(bp.getY()).getPiece();
		return op;
	}
	
	/**
	 * ritorna il colore del pezzo 
	 * che sta nella poszione passata
	 */
	public Optional<PlayerColor> getPieceColorAtPosition(BoardPosition bp) {
		Optional<Piece> op = this.getPieceAt(bp);
		if (!op.isPresent()) return Optional.empty();
		else return Optional.of(op.get().getOwner());
	}
	
	private static String pieceToString(Piece p, PlayerColor pc) {
		String pieceString = p.toString();
		if(pc.getNum() == PlayerColor.WHITE.getNum())
			pieceString = pieceString.toUpperCase();
					
		return pieceString;
	}
	
	public String stringifyStateForAI1v1(
			PlayerColor toMove, 
			boolean whiteCanShortCastle,
			boolean whiteCanLongCastle,
			boolean blackCanShortCastle,
			boolean blackCanLongCastle,
			BoardPosition behindCaptureEnPassant,
			int numMoves) {
		
		String[] fen = new String[6];
		
		
		// 0 > bianco > maiuscola
		// 1 > nero > minuscola
		
		// si scorre dai neri
		
		
		
		
		//CAMPO
		fen[0] = "";
		
		Collections.reverse(this.boardState);//perche si parte dai neri
		
		for(ArrayList<Cell> traversa : this.boardState) {
			int emptyCellFound = 0;

			for(Cell cell : traversa) {	
				
				Optional<Piece> p = cell.getPiece();
				if(p.isPresent()) {
					String pieceRappresentation = this.pieceToString(p.get(), p.get().getOwner());
					fen[0] = fen[0].concat(emptyCellFound == 0 ? "": String.valueOf(emptyCellFound)).concat(pieceRappresentation);
					emptyCellFound =0;
				}else {
					emptyCellFound++;
				}
				
			}
			
			fen[0] = fen[0].concat(emptyCellFound == 0 ? "": String.valueOf(emptyCellFound)).concat("/");
		}
		fen[0] = (new StringBuilder(fen[0])).deleteCharAt((fen[0].length()-1)).toString();
		Collections.reverse(this.boardState);

		///////////////////////////////////
		fen[1]= String.valueOf(toMove.getTxt().charAt(0));
		///////////////////////////////////
		fen[2]="";
		if(whiteCanShortCastle)fen[2]= fen[2].concat("K");
		if(whiteCanLongCastle)fen[2]= fen[2].concat("Q");
		if(blackCanShortCastle)fen[2]= fen[2].concat("k");
		if(blackCanLongCastle)fen[2]= fen[2].concat("q");
		if(fen[2].contentEquals(""))fen[2]= fen[2].concat("-");
		///////////////////////////////////
		if(behindCaptureEnPassant==null)fen[3]="-";
		else fen[3]=behindCaptureEnPassant.toString();
		///////////////////////////////////
		fen[4]="0";
		///////////////////////////////////
		int mosse = Math.floorDiv(2+numMoves, 2); // se loro contatno male
		fen[5]=String.valueOf( mosse )  ;
		
		
		return String.join(" ",fen);
	}
	
	/**
	 * controlla semplicemente che il re di un colore si tranquillo e non sotto scacco
	 */
	@Deprecated
	public boolean playersKingIsInCheck(PlayerColor kingColor) {
		ArrayList<BoardPosition> quadratiMinacciati = new ArrayList<>();
		BoardPosition kingPosition = findKing(kingColor).get().getPosition();
				
		//prendo dove si possono muovere tutti quelli del colore opposto<<<<<<< HEAD
		for(Piece pezzo : getListOfPieces()) {
			// se c'è il pezzo ed è nemico
			if( pezzo.getOwner() != kingColor) {
				// questa non va bene
				List<BoardPosition> possibleMoves = pezzo.getPossibleMoves(this);
				quadratiMinacciati.addAll(possibleMoves);
			}
		}
		for(ArrayList<Cell> riga : this.boardState) {
			for(Cell quadrato : riga) {
				Optional<Piece> pezzo = quadrato.getPiece();
				// se c'è il pezzo ed è nemico
				if(pezzo.isPresent() && pezzo.get().getOwner() != kingColor) {
					// questa non va bene
					List<BoardPosition> possibleMoves = pezzo.get().getPossibleMoves(this);
					quadratiMinacciati.addAll(possibleMoves);
				}else if(pezzo.isPresent() && pezzo.get() instanceof King && pezzo.get().getOwner() == kingColor){
					// gia che sto scorrendo la scacchiera
					// quando trovo il re da controllare mi prendo su la posizione
					kingPosition = pezzo.get().getPosition();
				}
			}
		}
		return quadratiMinacciati.contains(kingPosition);
	}
	
	@Deprecated
	public boolean playersKingIsInCheckMate(PlayerColor kingColor) {
		if (!playersKingIsInCheck(kingColor)) return false;
		//altrimenti so che il re è in scacco
		
		ArrayList<BoardPosition> quadratiMinacciati = new ArrayList<>();
		King king = findKing(kingColor).get();
		ArrayList<Piece> alleati = splitListOfPieces().get(kingColor);
		
		boolean qualcunoPuoFrapporsi = false;
		for(Piece pezzo : getListOfPieces()) {
			if(pezzo.getOwner() != kingColor) {
				List<BoardPosition> enemyPossibleMoves = pezzo.getPossibleMoves(this);
				
				for(Piece alleato : alleati) {
					if ( ! Collections.disjoint(
							enemyPossibleMoves, alleato.getPossibleMoves(this)
							)) qualcunoPuoFrapporsi = true;
					
				}					
				quadratiMinacciati.addAll(enemyPossibleMoves);
			}
		}
		if (qualcunoPuoFrapporsi) return false;

		
		return quadratiMinacciati.containsAll(king.getPossibleMoves(this));
	}
	
	@Deprecated
	public boolean matchIsInStaleMate() {
		boolean minPiece = checkPlayersHasMinimumPieces(); // qualcuno puo ancora dare scacco
		if(!minPiece)return true;
		
		for(Piece pezzo : getListOfPieces()) {
			if( ! pezzo.getPossibleMoves(this).isEmpty())
				return true;
		}
		
		return false;
	}
	
	/**
	 * sposta un pezzo da una posizione ad un altra
	 * se nella origine non c'è nulla -> Eccezione
	 * 
	 * se nella destinazione  c'è qualcosa -> viene sovrascritta (come catturare un pezzo)
	 */
	@Deprecated
	public void movePiece(BoardPosition from, BoardPosition to) throws Exception {
		//controllare che il pezzo ci sia
		/*ArrayList<Cell> rowFrom = this.boardState.get(from.getX());
		Cell opFrom = rowFrom.get(from.getY());
		if (opFrom.getPiece().isEmpty()) throw new Exception("no piece in this position");
		
		//prendere il pezzo dalla cella
		Piece p = opFrom.getPiece().get();
		opFrom.setPiece(Optional.empty());
		
		//trapiantarlo nella nuova posizione
		ArrayList<Cell> rowTo = this.boardState.get(to.getX());
		Cell opTo = rowTo.get(to.getY());
		opTo.setPiece(Optional.of(p));*/
		
		Optional<Piece> pieceToMove = this.boardState.get(from.getX()).get(from.getY()).getPiece();
		if(pieceToMove.isEmpty()) throw new Exception("no piece in this position");
		
		movesDone++;
		pieceToMove.get().setPosition(to);
		this.boardState.get(from.getX()).get(from.getY()).setPiece(Optional.empty());
		this.boardState.get(to.getX()).get(to.getY()).setPiece(pieceToMove);
		
	}
	
	/**
	 * ritorna un intera colonna
	 */
	public ArrayList<Cell> getColumn(int col) {
		ArrayList<Cell> colonna = new ArrayList<>();
		for(List<Cell> riga : this.boardState) {
			colonna.add(riga.get(col));
		}
		return colonna;
	}
	
	/**
	 * ritorna un intera riga
	 * @return 
	 */
	public ArrayList<Cell> getRow(int row) {
		return this.boardState.get(row);
	}
	
	
	/*
	public Cell[][] getCellMatrix(){
		Cell cells[][] = new Cell[numColumns][numRows];
		for (int i=0; i< numColumns; i++)
		{
			for (int j=0; j< numRows; j++)
			{
				cells[i][j]=this.boardState.get(i).get(j);
			}
		}
		return cells;
	}*/
	
	
	//#############
	// private 
	//#############
	
	private Optional<King> findKing(PlayerColor kingColor) {
		for(Piece pezzo : getListOfPieces()) {
			if(	pezzo instanceof King && pezzo.getOwner() == kingColor)
				return Optional.of((King) pezzo);					
		}
		return Optional.empty();
	}
	
	/**
	 * ritorva vero se un giocatore ha abbastanza pezzi
	 * per dare scacco matto a tutti gli altri
	 * 
	 * altrimenti (se tutti i giocatori non hanno sufficienti pezzi ) ritorna false
	 */
	private boolean checkPlayersHasMinimumPieces() {
		Map<PlayerColor, ArrayList<Piece>> piecesSplitted = splitListOfPieces();
		for(PlayerColor pc : PlayerColor.values()) {
			// significa che un colore ha ancora abbastanza pezzi per  
			// dare scacco a tutti gli altri quindi ritorno un vero
			if (playersHasMinimumPiecesSet(piecesSplitted.get(pc))){
				return true;
			}
		}
		return false;
	}
	
	// una volta che la scacchiera mi è passata (sapendo che è rettangolare) prendo b e h
	private void setColumnsAndRows() {
		this.numRows = this.boardState.size();
		this.numColumns = this.boardState.get(0).size();
	}
	
	//controlla che un giocaore abbia ancora abbastanza pezzi per dare scacco matto
	private boolean playersHasMinimumPiecesSet(ArrayList<Piece> playerPieceList) {
		// se c'è uno di questo set nei pezzi del user allora si puo andare avanti
		ArrayList<Piece> minPieceList1 = new ArrayList<>() { {
			add( new King());
			add( new Knight());
			add( new Bishop());
		} };
		
		ArrayList<Piece> minPieceList2 = new ArrayList<>() { {
			add( new King());
			add( new Bishop());
			add( new Bishop());
		} };
		
		ArrayList<Piece> minPieceList3 = new ArrayList<>() { {
			add( new King());
			add( new Rook());
		} };
			
		ArrayList<Piece> minPieceList4 = new ArrayList<>() { {
			add( new King());
			add( new Queen());
		} };
			
		ArrayList<Piece> minPieceList5 = new ArrayList<>() { {
			add( new King());
			add( new Knight());
			add( new Knight());
			add( new Knight());
		} };
		
		//la lista delle liste
		ArrayList<ArrayList<Piece>> minPieceLists = new ArrayList<>() {
			{
				add(minPieceList1);
				add(minPieceList2);
				add(minPieceList3);
				add(minPieceList4);
				add(minPieceList5);
			}
		};
		
		for(ArrayList<Piece> minPieceList : minPieceLists)
			if (playerPieceList.containsAll(minPieceLists))
				// se ha anche solo uno dei set mi basta
				return true;
			

		return false;
	}
	
	//scorre tutta la scacchiera e se c'è un pezzo lo mette nella lista da tornare
	private ArrayList<Piece> getListOfPieces(){
		ArrayList<Piece> pieceList = new ArrayList<Piece>();
		for(ArrayList<Cell> r : this.boardState) {
			for(Cell c : r) {
				//scorro tutti i pezzi
				if(c.getPiece().isPresent())
					pieceList.add(c.getPiece().get());
			}
		}
		return pieceList;
	}
	//ritorna scacchiera come array bidimensionale di celle
	public Cell[][] getCellMatrix(){
		int sizeX=boardState.size();
		int sizeY=boardState.get(0).size();
		Cell ret[][]=new Cell[sizeX][sizeY];
		for(int i=0; i<sizeX; i++) {
			for(int j=0; j<sizeY; j++) {
				ret[i][j]=boardState.get(i).get(j);
			}
		}
		return ret;
	}

	
	// divide i pezzi sulla scacchiera per colore
	private Map<PlayerColor, ArrayList<Piece>> splitListOfPieces(){
		//faccio una mappa con tutti i giocatori e una lista di pezzi per giocatore
		Map<PlayerColor, ArrayList<Piece>> pieces = new HashMap<>();
		for(PlayerColor pc : PlayerColor.values()) {
			pieces.put(pc, new ArrayList<Piece>());
		}
		
		//scorro tutti i pezzi, e in mase al colore lo metto nella sua key
		ArrayList<Piece> lp = getListOfPieces();
		for(Piece p : lp) {
			pieces.get(p.getOwner()).add(p);		
		}
		
		return pieces;
	}

	
	
	private String getStringification4v4() {
		String stringification = "";
		for(ArrayList<Cell> r : this.boardState) {
			for(Cell c : r) {
				String pieceString = null;
				if(!c.getPiece().isPresent()) {
					pieceString = "--";
				}
				else {
					String l = c.getPiece().get().toString().toUpperCase() ;
					int n = c.getPiece().get().getOwner().getNum();
					pieceString= l+String.valueOf(n);
				}
				stringification = stringification.concat(pieceString);
			}
			stringification = stringification.concat("/");
		}
		return stringification;
	}
	
	public ArrayList<ArrayList<Cell>> copyStateByValue() throws Exception {
		ArrayList<ArrayList<Cell>> copiedBoard = BoardSchema.buildBoard(this.getStringification4v4());
		for (int i=0; i<copiedBoard.size(); i++)
		{
			for (int j=0; j< copiedBoard.get(i).size(); j++)
			{
				Cell oldCell=this.boardState.get(i).get(j);
				Cell newCell=copiedBoard.get(i).get(j);
				if (oldCell.getPiece().isPresent() && oldCell.getPiece().get() instanceof King  && !((King)oldCell.getPiece().get()).getIsFirst())
				{
					((King)newCell.getPiece().get()).markIsFirst();
				}
			}
		}
		return copiedBoard;
	}
	
	

	//#############
	// getter, nessuno setta un cazzo senza il mio permesso
	//#############
	public Integer getNumColumns() {
		return numColumns;
	}

	public Integer getNumRows() {
		return numRows;
	}

	public ArrayList<ArrayList<Cell>> getBoardState() {
		return boardState;
	}

	public void setBoard(ArrayList<ArrayList<Cell>> newChessBoard) {
		this.boardState = newChessBoard;
		this.setColumnsAndRows();
	}
	





}
