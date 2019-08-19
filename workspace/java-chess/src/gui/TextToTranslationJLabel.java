package gui;
import javax.swing.JLabel;

public class TextToTranslationJLabel extends TextToTranslation {
	
	private JLabel label;

	public TextToTranslationJLabel(@SuppressWarnings("exports") JLabel label, String translation_id)
	{
		this.label=label;
		setTranslation(translation_id);
	}

	@Override
	public void updateTranslation() 
	{
		label.setText(getColoredtext());
	}

}
