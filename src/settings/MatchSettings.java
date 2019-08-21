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
	
	//Lista di skin folders gia conosciute (per i .JAR)
	private static String[] knownJARSkinFolders=new String[] {"standard","golden"};

    /**
     * Get paths to all installed folders that contains a skin pack..
     * @return Path of the installed skin packs.
     */
	public static String[] getSkinFolders()	{
		if (CrossPlatformResources.isJAR())	{
			return knownJARSkinFolders;
		}
		else{
	    	String resources_path="/resources/";
	       
			File[] directories = CrossPlatformResources.getResourceFile(resources_path).listFiles(new FileFilter() {
			    public boolean accept(File file) {
			        return file.isDirectory();
			    }
			});
			

			return DirectoriesToStrings(directories);
		}
	}
    /**
     * Translate an array of Files into an array of string of the Paths to those files.
     * @param files Files to translate into string paths.
     * @return A string array of all paths.
     */
	public static String[] DirectoriesToStrings(File[] files)
	{
		String[] ret=new String[files.length];
		for (int i=0; i<files.length; i++)
			ret[i]=files[i].getName();
		return ret;
	}
}
