package settings;
/**
 * 
 * @author Angela Cortecchia
 *
 */
public class GlobalSettingsImpl implements GlobalSettings {

	public CurrentLanguage lang;
	public Mode m;
	public Difficulty diff;
	public Colors color;
	public String name;
	public int width;
	public int height;
	public static boolean isHintEnabled = true;
	public static boolean isAudioEnabled = true;
	//public static boolean isTimeEnabled = true;
	public boolean showHis = false;
	
	public static GlobalSettingsImpl globalSettings = new GlobalSettingsImpl();
	
	
	public CurrentLanguage currLang(final CurrentLanguage lang) {
		return this.lang = lang;
	}
	
	public Mode currMode(final Mode m) {
		return this.m=m;
	}
	
	public Difficulty currDifficulty(final Difficulty diff) {
		return this.diff = diff;
	}
	
	public Colors currColor(final Colors color) {
		return this.color = color;
	}
	
	@Override
	public CurrentLanguage setLanguage() {
		return this.lang;
	}
	
	@Override
		public Mode setGameMode() {
			return this.m;
	}
	
	public Difficulty setDifficulty() {
		return this.diff;
	}
	
	public Colors setColor() {
		return this.color;
	}
	
	public boolean hintsEnabled(boolean enable) {
		return isHintEnabled = enable;
	}

	public boolean soundsEnabled(boolean enable) {
		return isAudioEnabled = enable;
	}

	public String setPlayerName(final String username) {
		return this.name = username;
	}
//	
//	public boolean timeEnabled(boolean enable) {
//		return isTimeEnabled = enable;
//	}

	public boolean showHistory(boolean enable) {
		return this.showHis = enable;	
	}
}