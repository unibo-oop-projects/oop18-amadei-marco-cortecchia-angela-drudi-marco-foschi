package gui;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

import logic.PlayerType;
import settings.MatchSettings;
import settings.MatchSettings.GameMode;
import settings.MatchSettings.GameTime;
import settings.MatchSettings.Difficulty;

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
    private JTextField playerName1=new JTextField();
    private JTextField playerName2=new JTextField();
    private JCheckBox isPlayer1AI=new JCheckBox();
    private JCheckBox isPlayer2AI=new JCheckBox();
    private JSpinner matchNumber = new JSpinner();
    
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
        File[] folders=MatchSettings.getSkinFolders();
        for (int i=0; i<folders.length; i++) 
        	skinsDD.addItem(folders[i].getName());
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


        //TIME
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
        
        JLabel label;
        Dimension dim=new Dimension(100,20);
        
        //>>>player 1
        constraints.gridx = 0;
        constraints.gridy = 5;
        label=new JLabel("Player 1 Name");
        label.setForeground(Color.white);
        MainPanel.add(label,constraints);

        constraints.gridx = 1;
        constraints.gridy = 5;
        playerName1=new JTextField();
        playerName1.setText("Game Host");
        playerName1.setSize(dim);
        //playerName1.setForeground(Color.white);
        MainPanel.add(playerName1,constraints);
        
        constraints.gridx = 2;
        constraints.gridy = 5;
        isPlayer1AI=new JCheckBox("Is AI");
        isPlayer1AI.setSelected(false);
        //isPlayer1AI.setForeground(Color.white);
        MainPanel.add(isPlayer1AI,constraints);
        
        //>>>player 2
        constraints.gridx = 0;
        constraints.gridy = 6;
        label=new JLabel("Player 2 Name");
        label.setForeground(Color.white);
        MainPanel.add(label,constraints);

        constraints.gridx = 1;
        constraints.gridy = 6;
        playerName2=new JTextField();
        playerName2.setSize(dim);
        playerName2.setText("Opponent");
        //playerName2.setForeground(Color.white);
        MainPanel.add(playerName2,constraints);
        
        constraints.gridx = 2;
        constraints.gridy = 6;
        isPlayer2AI=new JCheckBox("Is AI");
        isPlayer2AI.setSelected(true);
        //isPlayer2AI.setForeground(Color.white);
        MainPanel.add(isPlayer2AI,constraints);
        
        //matches
        constraints.gridx = 0;
        constraints.gridy = 7;
        label=new JLabel("Matches");
        label.setForeground(Color.white);
        MainPanel.add(label,constraints);

        constraints.gridx = 1;
        constraints.gridy = 7;
        matchNumber=new JSpinner(new SpinnerNumberModel(1, 1, 10, 1));
        matchNumber.setForeground(Color.white);
        MainPanel.add(matchNumber,constraints);
        
        

        //new game button
        newGame.addActionListener(e -> {try {
			StartNewGame();
		} catch (Exception e1) {
			e1.printStackTrace();
		}});
        new TextToTranslationJButton(newGame,"newgame");
        constraints.gridx = 1;
        constraints.gridy = 8;
        newGame.setBackground(Color.WHITE);
        newGame.setForeground(Color.BLACK);
        MainPanel.add(newGame,constraints);
        
        
        //close button
        close.addActionListener(e -> {Back();});
        //new TextToTranslationJButton(close,"back");
        constraints.gridx = 0;
        constraints.gridy = 8;
        close.setBackground(Color.WHITE);
        close.setForeground(Color.BLACK);
        MainPanel.add(close,constraints);
        
        //FRAME OPTIONS
        add(MainPanel);
        setSize(800, 600);
        pack();
        setVisible(true);
    }

    private void StartNewGame() throws Exception
    {
    	System.out.println("New game started!");
    	PlayerType players[]=new PlayerType[] {new PlayerType(isPlayer1AI.isSelected(),playerName1.getText()),new PlayerType(isPlayer2AI.isSelected(),playerName2.getText())};
    	
    	Difficulty diff=Difficulty.values()[difficultyDD.getSelectedIndex()];
    	GameMode gmode=GameMode.values()[gameModeDD.getSelectedIndex()];
    	GameTime gtime=GameTime.values()[timeDD.getSelectedIndex()];
    	String skinDirectory=MatchSettings.getSkinFolders()[skinsDD.getSelectedIndex()].getName();

    	new MatchManager(diff,gmode,skinDirectory, gtime,players);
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