package settings;

public class SettingImpl implements Setting {

	public CurrentLanguage lang;
	public Mode m;
	public Difficulty diff;
	public Colors color;
	public String name;
	public int width;
	public int height;
	public boolean isHintEnabled = true;
	public boolean isAudioEnabled = true;
	public boolean showHis = false;
	
	public static SettingImpl globalSettings=new SettingImpl();//Marco
	
	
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
/*
	@Override
	public boolean timeEnabled(boolean enable) {
		return this.isTimeEnable = enable;
	}*/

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
