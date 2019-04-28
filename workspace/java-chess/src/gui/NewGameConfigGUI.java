package gui;

import java.awt.Color;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import settings.MatchSettings;

public class NewGameConfigGUI extends JFrame
{
	private static final long serialVersionUID = 1L;

    private JButton newGame = new JButton("New Game");
    private JButton close = new JButton("Back");
    private JLabel up_title = new JLabel("<html><font color='yellow'>New Game</font><font color='red'></font>");
    private JComboBox<String> difficultyDD= new JComboBox<>();
    private JComboBox<String> gameModeDD= new JComboBox<>();
    private JComboBox<String> skinsDD= new JComboBox<>();
    private JComboBox<String> timeDD= new JComboBox<>();
    
    public NewGameConfigGUI(){
        super("Java Chess");//chiama costruttore di base
   
        
        //SETUP MAIN PANEL
        JPanel MainPanel = new JPanel(new GridBagLayout());
        MainPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "<html><font color='white'>New Game"));
        GridBagConstraints constraints = new GridBagConstraints();
        MainPanel.setOpaque(true);
        MainPanel.setBackground(Color.GRAY);
        MainPanel.setForeground(Color.BLACK);

        constraints.anchor = GridBagConstraints.CENTER;
        constraints.insets = new Insets(10, 10, 10, 10);

        //TITLE
        constraints.gridx = 1;
        constraints.gridy = 0;
        new TextToTranslationJLabel(up_title,"newgame");
        MainPanel.add(up_title,constraints);
        up_title.setForeground(Color.white);

        //DIFFICULTY
        constraints.gridx = 0;
        constraints.gridy = 1;
        JLabel label1=new JLabel("Difficulty");
        label1.setForeground(Color.white);
        MainPanel.add(label1,constraints);
        //new TextToTranslationJLabel(label1,"difficulty");
        //SETUP DIFFICULTY SCROLL DOWN
        for (MatchSettings.Difficulty diff : MatchSettings.Difficulty.values()) 
        	difficultyDD.addItem(diff.toString());
        ActionListener al = new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
            }
        };
        difficultyDD.addActionListener(al);
        difficultyDD.setBackground(Color.WHITE);
        difficultyDD.setForeground(Color.BLACK);
        constraints.gridx = 1;
        constraints.gridy = 1;
        MainPanel.add(difficultyDD,constraints);


        //GAMEMODE
        constraints.gridx = 0;
        constraints.gridy = 2;
        JLabel label2=new JLabel("Game mode");
        label2.setForeground(Color.white);
        MainPanel.add(label2,constraints);
        //new TextToTranslationJLabel(label2,"gamemode");
        //SETUP GAMEMODE SCROLL DOWN
        for (MatchSettings.GameMode diff : MatchSettings.GameMode.values()) 
        	gameModeDD.addItem(diff.toString());
        ActionListener al2 = new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
            }
        };
        gameModeDD.addActionListener(al2);
        gameModeDD.setBackground(Color.WHITE);
        gameModeDD.setForeground(Color.BLACK);
        constraints.gridx = 1;
        constraints.gridy = 2;
        MainPanel.add(gameModeDD,constraints);


        //SKINS
        constraints.gridx = 0;
        constraints.gridy = 3;
        JLabel label3=new JLabel("Skin pack");
        label3.setForeground(Color.white);
        MainPanel.add(label3,constraints);
        //new TextToTranslationJLabel(label3,"skinpack");
        //SETUP SKINS SCROLL DOWN
        for (MatchSettings.PiecesSkin diff : MatchSettings.PiecesSkin.values()) 
        	skinsDD.addItem(diff.toString());
        ActionListener al3 = new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
            }
        };
        skinsDD.addActionListener(al3);
        skinsDD.setBackground(Color.WHITE);
        skinsDD.setForeground(Color.BLACK);
        constraints.gridx = 1;
        constraints.gridy = 3;
        MainPanel.add(skinsDD,constraints);


        //SKINS
        constraints.gridx = 0;
        constraints.gridy = 4;
        JLabel label4=new JLabel("Time settings");
        label4.setForeground(Color.white);
        MainPanel.add(label4,constraints);
        //new TextToTranslationJLabel(label4,"timesettings");
        //SETUP TIME SCROLL DOWN
        for (MatchSettings.GameTime diff : MatchSettings.GameTime.values()) 
        	timeDD.addItem(diff.toString());
        ActionListener al4 = new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
            }
        };
        timeDD.addActionListener(al4);
        timeDD.setBackground(Color.WHITE);
        timeDD.setForeground(Color.BLACK);
        constraints.gridx = 1;
        constraints.gridy = 4;
        MainPanel.add(timeDD,constraints);
        

        //new game button
        newGame.addActionListener(e -> {StartNewGame();});
        new TextToTranslationJButton(newGame,"newgame");
        constraints.gridx = 1;
        constraints.gridy = 5;
        newGame.setBackground(Color.WHITE);
        newGame.setForeground(Color.BLACK);
        MainPanel.add(newGame,constraints);
        
        
        //close button
        close.addActionListener(e -> {Back();});
        //new TextToTranslationJButton(close,"back");
        constraints.gridx = 0;
        constraints.gridy = 5;
        close.setBackground(Color.WHITE);
        close.setForeground(Color.BLACK);
        MainPanel.add(close,constraints);
        
        //FRAME OPTIONS
        add(MainPanel);
        setSize(800, 600);
        pack();
        setVisible(true);
    }

    private void StartNewGame()
    {
    	System.out.println("New game started!");
    	new BoardGUI();
    	Close();
    }
    
    private void Back()
    {
    	Close();
    }
    private void Close()
    {
    	setVisible(false); //you can't see me!
    }
}