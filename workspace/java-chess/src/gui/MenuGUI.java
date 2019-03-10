package gui;

/**
 * Marco Amadei
 * 10/03/2018
 * 
 * MenuGui: Classe per gestire tramite interfaccia GUI il menu principale di Java Chess
 */

import javax.swing.*;
import java.util.*;
import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;


public class MenuGUI extends JFrame{
    
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;
    private JButton newGame = new JButton("New Game");
    private JButton settings = new JButton("Settings");
    private JButton statistics = new JButton("Statistics");
    private JLabel up_title = new JLabel("<html><font color='yellow'>Java Chess</font><font color='red'> - Development Build</font>");
    private JComboBox<String> languageDropDown= new JComboBox<>();
    
    String []languages=new String[] {"Italian","Mandarinian","Greek", "Lingua di ghini"};
    
    public MenuGUI(){
        super("Java Chess");
   
        
        //SETUP MAIN PANEL
        JPanel MainPanel = new JPanel(new GridBagLayout());
        MainPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "<html><font color='white'>Main Menu"));
        GridBagConstraints constraints = new GridBagConstraints();
        MainPanel.setOpaque(true);
        MainPanel.setBackground(Color.BLACK);
        MainPanel.setForeground(Color.BLACK);

        constraints.anchor = GridBagConstraints.CENTER;
        constraints.insets = new Insets(10, 10, 10, 10);

        //TITLE
        constraints.gridx = 1;
        constraints.gridy = 0;
        MainPanel.add(up_title,constraints);

        //new game button
        newGame.addActionListener(e -> {StartNewGame();});
        constraints.gridx = 1;
        constraints.gridy = 1;
        newGame.setBackground(Color.WHITE);
        newGame.setForeground(Color.BLACK);
        MainPanel.add(newGame,constraints);
        
        //Statistics window button
        statistics.setBackground(Color.WHITE);
        statistics.setForeground(Color.BLACK);
        constraints.gridx = 1;
        constraints.gridy = 2;
        MainPanel.add(statistics,constraints);
        
        //Settings window button
        settings.setBackground(Color.WHITE);
        settings.setForeground(Color.BLACK);
        constraints.gridx = 1;
        constraints.gridy = 3;
        MainPanel.add(settings,constraints);


        //SETUP LANGUAGE SCROLL DOWN
        for (String s:languages)
        	languageDropDown.addItem(s);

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
        constraints.gridx = 1;
        constraints.gridy = 5;
        MainPanel.add(languageDropDown,constraints);
        
        
        //FRAME OPTIONS
        add(MainPanel);
        setSize(800, 600);
        pack();
        setVisible(true);
    }
    
	private void OnLanguageChanged(String newLanguage)
    {
    	System.out.println("language changed: "+newLanguage/*+languageDropDown.getSelectedItem().toString().contains(combo)*/);
    }
    
    private void StartNewGame()
    {
    	System.out.println("New game started!");
    }

}
