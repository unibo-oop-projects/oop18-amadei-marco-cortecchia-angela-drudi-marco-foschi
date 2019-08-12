package profile;

public interface Ranking {
	
	void addMatch();

	boolean createMyFile() throws IOException;
	
	void writeOnFile() throws IOException;
}
