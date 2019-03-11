package settings;

public class SettingImpl implements Setting {

	public CurrentLanguage lang;
	public Mode m;
	public String name;
	public int width;
	public int height;
	public boolean isHintEnabled = false;
	public boolean isTimeEnable = false;
	public boolean showHis = false;
	
	
	public CurrentLanguage currLang(final CurrentLanguage lang) {
		return this.lang = lang;
	}
	
	public Mode currMode(final Mode m) {
		return this.m=m;
	}
	
	@Override
	public CurrentLanguage getLanguage() {
		return this.lang;
	}
	
	@Override
		public Mode setGameMode() {
			return this.m;
	}
	
	@Override
	public boolean hintsEnabled(boolean enable) {
		return this.isHintEnabled = enable;
	}

//	@Override
//	public boolean soundsEnabled() {
//		// TODO Auto-generated method stub
//		return false;
//	}

	@Override
	public String setPlayerName(final String username) {
		return this.name = username;
	}

	@Override
	public boolean timeEnabled(boolean enable) {
		return this.isTimeEnable = enable;
	}

	@Override
	public boolean showHistory(boolean enable) {
		return this.showHis = enable;
	}

	@Override
	public void setBoardDimension(int width, int height) {
		this.width = width;
		this.height = height;
	}

}
