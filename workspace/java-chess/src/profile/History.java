package profile;

import java.io.IOException;

public interface History {

	boolean createMyFile() throws IOException;
	
	void writeOnFile() throws IOException;
}
