package gui;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import settings.Translations;

public abstract class TextToTranslation 
{
	public static List<TextToTranslation> buttonTotranslate=new ArrayList<TextToTranslation>();
	
	private String translation_method="";
	
	public void setTranslation(String translation_id)
	{
		this.translation_method=translation_id;
		updateTranslation();
		buttonTotranslate.add(this);
	}
	
	public void updateTranslation() 
	{
		System.out.print("ESTENDIMI");
	}
	
	public static void updateAllTranslations()
	{
		buttonTotranslate.removeAll(Collections.singleton(null));//remove all null (if buttton has been reoved)
		for (int i=0; i<buttonTotranslate.size(); i++)
			if (buttonTotranslate.get(i)!=null)
				buttonTotranslate.get(i).updateTranslation();
	}
	
	public String getColoredtext()
	{
		return (String) Translations.getTranslation(translation_method);
	}
}
