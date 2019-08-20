package settings;

import java.io.File;
import java.io.FileFilter;

/**
 * 
 * @author Angela Cortecchia
 *
 */
public class MatchSettings 
{	
	public enum Difficulty {
		EASY,
		NORMAL,
		HARD
	}
	public enum GameMode {
		STANDARD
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
		STANDARD,
		CORVOSTUDIO
	}
	
	//skin folders gia conosciute (per i JAR)
	private static String[] knownJARSkinFolders=new String[] {"standard","golden"};
	
	public static String[] getSkinFolders()	{
		if (CrossPlatformResources.isJAR())	{
			return knownJARSkinFolders;
		}
		else{
	    	String resources_path="/resources/";
	    	
	        /*ClassLoader loader = Thread.currentThread().getContextClassLoader();
	        URL url = loader.getResource(resources_path);
	        String path = url.getPath();*/
	       
			File[] directories = CrossPlatformResources.getResourceFile(resources_path).listFiles(new FileFilter() {
			    public boolean accept(File file) {
			        return file.isDirectory();
			    }
			});
			
			if (directories!=null)
				System.out.println("Num of dirs: "+directories.length);
			else
				System.out.println("oh oh something wrong occurred"); //TODO scrivi qualcosa

			return DirectoriesToStrings(directories);
		}
	}
	public static String[] DirectoriesToStrings(File[] files)
	{
		String[] ret=new String[files.length];
		for (int i=0; i<files.length; i++)
			ret[i]=files[i].getName();
		return ret;
	}
}
