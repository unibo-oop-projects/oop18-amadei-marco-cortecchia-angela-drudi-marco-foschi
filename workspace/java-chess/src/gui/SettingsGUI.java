package gui;

/**
 * Marco Amadei
 * 16/03/2018
 * 
 * SettingsGUI: Classe per gestire tramite interfaccia GUI le impostazioni
 */

import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;

import settings.*;

public class SettingsGUI extends JFrame
{
    
    //bottoni
	private static final long serialVersionUID = 1L;
    private JButton close = new JButton("Close");
    private JLabel up_title = new JLabel("<html><font color='yellow'>Settings</font><font color='red'></font>");
    private JComboBox<String> languageDropDown= new JComboBox<>();
    
    //variabili di supporto
    
    public SettingsGUI(){
        super("Java Chess");//chiama costruttore di base
   
        
        //SETUP MAIN PANEL
        JPanel MainPanel = new JPanel(new GridBagLayout());
        MainPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "<html><font color='white'>Settings"));
        GridBagConstraints constraints = new GridBagConstraints();
        MainPanel.setOpaque(true);
        MainPanel.setBackground(Color.GRAY);
        MainPanel.setForeground(Color.BLACK);

        constraints.anchor = GridBagConstraints.CENTER;
        constraints.insets = new Insets(10, 10, 10, 10);

        //TITLE
        constraints.gridx = 0;
        constraints.gridy = 0;
        new TextToTranslationJLabel(up_title,"settings");
        MainPanel.add(up_title,constraints);
        up_title.setForeground(Color.white);

        //new game button
        close.addActionListener(e -> {SaveAndClose();});
        new TextToTranslationJButton(close,"close");
        constraints.gridx = 0;
        constraints.gridy = 2;
        close.setBackground(Color.WHITE);
        close.setForeground(Color.BLACK);
        MainPanel.add(close,constraints);


        //SETUP LANGUAGE SCROLL DOWN
        for (settings.Translations.Language lang : Translations.Language.values()) 
        {
        	languageDropDown.addItem(lang.toString());
        }

        ActionListener al = new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                @SuppressWarnings("rawtypes")
                String item = ((String)((JComboBox)e.getSource()).getSelectedItem());
                OnLanguageChanged(item);
            }
        };
        languageDropDown.addActionListener(al);

        languageDropDown.setBackground(Color.WHITE);
        languageDropDown.setForeground(Color.BLACK);
        constraints.gridx = 0;
        constraints.gridy = 1;
        MainPanel.add(languageDropDown,constraints);
        
        
        //FRAME OPTIONS
        add(MainPanel);
        setSize(800, 600);
        pack();
        setVisible(true);
    }
    
	private void OnLanguageChanged(String newLanguage)
    {
    	Translations.setlanguage(Translations.Language.valueOf(newLanguage));
    }
    
    private void SaveAndClose()
    {
    	System.out.println("Settings saved!");
    	setVisible(false); //you can't see me!
    }
    
    public void OpenSettings()
    {
    	setVisible(true);
    }
}
