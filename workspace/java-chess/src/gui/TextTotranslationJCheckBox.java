package gui;
import javax.swing.JCheckBox;

public class TextTotranslationJCheckBox extends TextToTranslation {

	private JCheckBox checkbox;

	public TextTotranslationJCheckBox(JCheckBox checkbox, String translation_id)
	{
		this.checkbox=checkbox;
		setTranslation(translation_id);
	}

	@Override
	public void updateTranslation() 
	{
		checkbox.setText(getColoredtext());
	}
}
