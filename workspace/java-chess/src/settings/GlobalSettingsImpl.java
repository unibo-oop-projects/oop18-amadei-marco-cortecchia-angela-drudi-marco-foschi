package settings;

public class GlobalSettingsImpl implements GlobalSettings {

	public CurrentLanguage lang;
	public String name;
	public int width;
	public int height;
	public boolean isHintEnabled = false;
	public boolean isTimeEnable = false;
	public boolean showHis = false;
	public boolean sound = false;
	
		@Override
	public CurrentLanguage setLanguage() {
		return this.lang;
	}

		//TODO USELESS???
//	public CurrentLanguage currLang(final CurrentLanguage lang) {
//		return this.lang = lang;
//	}
	
	@Override
	public boolean hintsEnabled(boolean enable) {
		return this.isHintEnabled = enable;
	}

	@Override
	public String setPlayerName(final String username) {
		return this.name = username;
	}

	@Override
	public boolean soundsEnabled() {
		return this.sound=true;
	}

	@Override
	public boolean timeEnabled(boolean enable) {
		return this.isTimeEnable = enable;
	}

	@Override
	public boolean showHistory(boolean enable) {
		return this.showHis = enable;
	}

	//TODO need 2 different methods to get it?
	@Override
	public void setBoardDimension(int width, int height) {
		this.width = width;
		this.height = height;
	}
}
