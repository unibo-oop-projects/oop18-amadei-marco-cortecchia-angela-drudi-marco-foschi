package settings;

import java.io.File;
import java.io.FileFilter;
import java.net.URL;

public class MatchSettings 
{	
	public enum Difficulty {
		easy,
		normal,
		hard
	}
	public enum GameMode {
		standard
	}
	public enum GameTime {
		disabled,
		max10Seconds,
		max30Sedonds,
		max2Minutes,
		max5Minutes,
		max10Minutes
	}
	public enum PiecesSkin {
		standard,
		corvostudio
	}
	
	public static File[] getSkinFolders()
	{
    	String resources_path="resources/";
    	
        ClassLoader loader = Thread.currentThread().getContextClassLoader();
        URL url = loader.getResource(resources_path);
        String path = url.getPath();
        System.out.println(path);
        
		File[] directories = new File(path).listFiles(new FileFilter() {
		    public boolean accept(File file) {
		        return file.isDirectory();
		    }
		});
		
		System.out.println(directories.length);
		return directories;
	}
}
