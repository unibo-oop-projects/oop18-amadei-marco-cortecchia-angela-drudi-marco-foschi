package gui;
import javax.swing.JButton;


public class TextToTranslationJButton extends TextToTranslation 
{
	private JButton button;

	public TextToTranslationJButton(@SuppressWarnings("exports") JButton button, String translation_id)
	{
		this.button=button;
		setTranslation(translation_id);
	}

	@Override
	public void updateTranslation() 
	{
		button.setText(getColoredtext());
	}

}
