package gui;

import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

/**
 * Marco Amadei
 * 10/03/2018
 * 
 * MenuGui: Classe per gestire tramite interfaccia GUI il menu principale di Java Chess
 */

import javax.swing.*;

import Sound.Audio;

import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.io.IOException;/*
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;*/


public class MenuGUI extends JFrame{


	private static final long serialVersionUID = 1L;
	
	//bottoni
    private JButton newGame = new JButton("New Game");
    private JButton settings = new JButton("Settings");
    private JButton statistics = new JButton("Statistics");
    private JButton closeAll = new JButton("Close");
    private JLabel up_title = new JLabel("<html><font color='yellow'>Java Chess</font><font color='red'> - Development Build</font>");
    
    //variabili di supporto
	static SettingsGUI openedSettings=null;
    
    
    public MenuGUI(){
        super("Java Chess");//chiama costruttore di base
   
        
        //SETUP MAIN PANEL
        JPanel MainPanel = new JPanel(new GridBagLayout());
        MainPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "<html><font color='white'>Main Menu"));
        GridBagConstraints constraints = new GridBagConstraints();
        MainPanel.setOpaque(true);
        MainPanel.setBackground(Color.GRAY);
        MainPanel.setForeground(Color.BLACK);

        constraints.anchor = GridBagConstraints.CENTER;
        constraints.insets = new Insets(10, 10, 10, 10);

        //TITLE
        constraints.gridx = 1;
        constraints.gridy = 0;
        MainPanel.add(up_title,constraints);

        //new game button
        newGame.addActionListener(e -> {CreateNewGame();});
        new TextToTranslationJButton(newGame,"newgame");
        constraints.gridx = 1;
        constraints.gridy = 1;
        newGame.setBackground(Color.WHITE);
        newGame.setForeground(Color.BLACK);
        MainPanel.add(newGame,constraints);
        
        //Statistics window button
        statistics.addActionListener(e -> {WatchStatistics();});
        statistics.setBackground(Color.WHITE);
        statistics.setForeground(Color.BLACK);
        new TextToTranslationJButton(statistics,"statistics");
        constraints.gridx = 1;
        constraints.gridy = 2;
        MainPanel.add(statistics,constraints);
        
        //Settings window button
        settings.addActionListener(e -> {OpenSettingsGUI();});
        settings.setBackground(Color.WHITE);
        settings.setForeground(Color.BLACK);
        new TextToTranslationJButton(settings,"settings");
        constraints.gridx = 1;
        constraints.gridy = 3;
        MainPanel.add(settings,constraints);

        //Settings window button
        closeAll.addActionListener(e -> {System.exit(0);});
        closeAll.setBackground(Color.WHITE);
        closeAll.setForeground(Color.BLACK);
        new TextToTranslationJButton(closeAll,"close");
        constraints.gridx = 1;
        constraints.gridy = 4;
        MainPanel.add(closeAll,constraints);
       
        
        //FRAME OPTIONS
        add(MainPanel);
        setSize(800, 600);
        pack();
        setVisible(true);
    }
    
	
	private void OpenSettingsGUI()
	{
		Audio.playSound("src\\clips\\button_01.wav");
		
		if (openedSettings!=null)
		{
			openedSettings.OpenSettings();
		}
		else
		{
			openedSettings=new SettingsGUI();
		}
	}
    
    private void CreateNewGame()
    {
		Audio.playSound("src\\clips\\button_01.wav");
    	new NewGameConfigGUI();
    }

    
    private void WatchStatistics()
    {
		Audio.playSound("src\\clips\\button_01.wav");
    	/*
    	 CIAO 
    	 QUESTA FUNZIONE E' TUTTA TUA
    	 FACCI QUELLO CHE VUOI
    	 ESSA SODDISFERA' OGNI TUO DESIDERIO
    	 BASTA SOLO CHE GLIELO CHIEDI
    	 */
    }
}
