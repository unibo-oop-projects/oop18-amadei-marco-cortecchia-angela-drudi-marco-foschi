package profile;

public class RankingImpl implements Ranking {

	static String path = "C:/Ranking.txt";
	private int maxRead = 5000;
	
	//lista non ordinata di classi con info della partita
	//SERIALIZZAZIONE
	//prima di mostrarlo lo si ordina
	
	public List<PlayerImpl> list = new ArrayList<>();	//serializzazione
	
	public RankingImpl() {
		try {
			createMyFile();
		} catch (IOException e) {
			e.printStackTrace();
		}	
	}
	
	private void addMatch(){
		list.add(new PlayerImpl); //TODO needs more paramethers? 
	}
	
	
	public boolean createMyFile() throws IOException {
		File file = new File(path);
		if(file.exists() || file.createNewFile()) {
			FileWriter fw = new FileWriter(path);
			return true;
		}
		else {
			System.out.println("An error occurred creating file " + path);
			return false;
		}
	}
	
	public void writeOnFile() throws IOException{
		if(createMyFile()) {
			try {
				File file = new File(path);
				FileWriter fw = new FileWriter(file);
				fw.write("-Player: " + UserImpl.username + "\n\t-Points: " + PlayerImpl.points + "\n\t-Number of moves: " 
						+ PlayerImpl.nMoves + "\n\t-Difficulty: " + PlayerImpl.diff + "\n\t-Victory: " + PlayerImpl.victory + "\n\n\n");
				//TODO in fw.write mancano i dati riguardanti a giorno, orario e durata partita
				fw.flush();
				fw.close();
			} catch(IOException e){
				e.printStackTrace();
			}
		}else {
			System.out.println("An error occurred.");
		}
	}	
}
