package gui;

/**
 * Marco Amadei
 * 16/03/2018
 * 
 * BoardGUI: Classe standard overiddabile per generare vari tipi di GUI (2 players, 4 players ecc...)
 */

import java.awt.Color;
import java.awt.Dimension;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.GridLayout;
import java.awt.Insets;/*
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;*/

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

import board.BoardPosition;
import javafx.scene.layout.Border;
import player.PlayerColor;

public class BoardGUI extends JFrame
{
	//GameLogic gamelogic; 
    
    //bottoni
	private static final long serialVersionUID = 1L;
    private JButton[][] celle;
    private JButton help=new JButton("Help");
    private JButton close=new JButton("Close");
    private JLabel turno = new JLabel("<html><font color='yellow'>Turno</font><font color='red'><br>Player 1");
    
    public BoardGUI(){
        super("Java Chess");//chiama costruttore di base
   
        
        //SETUP MAIN PANEL
        JPanel MainPanel = new JPanel(new GridBagLayout());
        MainPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), "<html><font color='white'>Singleplayer"));
        GridBagConstraints constraints = new GridBagConstraints();
        MainPanel.setOpaque(true);
        MainPanel.setBackground(Color.GRAY);
        MainPanel.setForeground(Color.BLACK);

        constraints.anchor = GridBagConstraints.CENTER;
        constraints.insets = new Insets(10, 10, 10, 10);

       PlayerColor c=PlayerColor.BLACK;
       int maxI=8;//usare gamelogic.board.getX()
       int maxJ=8;//usare gamelogic.board.getY()
       JPanel board= new JPanel(new GridLayout(maxI,maxJ));
       board.setBorder(new LineBorder(Color.BLACK));
       celle=new JButton[maxI][maxJ];
        for (int i=0; i< maxI; i++)
        {
        	for (int j=0; j<maxJ; j++)//crea in base a comè la scacchiera e a quali pezzi ci sono
        	{
        		celle[i][j]=new JButton("");//Creare cella in base a tipo di cella che sta effettivamente nella scacchiera
        		if (c==PlayerColor.BLACK)
        		{
        			celle[i][j].setBackground(Color.WHITE);
        			celle[i][j].setForeground(Color.BLACK);
        			c=PlayerColor.WHITE;
        		}
        		else
        		{
        			celle[i][j].setBackground(Color.BLACK);
        			celle[i][j].setForeground(Color.WHITE);
        			c=PlayerColor.BLACK;
        		}
        		celle[i][j].setPreferredSize(new Dimension(40, 40));
        		celle[i][j].setSize(40, 40);
                constraints.gridx = i;
                constraints.gridy = j;
                celle[i][j].setBorder(null);
                board.add(celle[i][j],constraints);
        	}
        	c=(c==PlayerColor.WHITE? PlayerColor.BLACK: PlayerColor.WHITE);
        }
        constraints.gridx = 1;
        constraints.gridy = 0;
        MainPanel.add(board,constraints);

        //help button
        help.setBackground(Color.WHITE);
        help.setForeground(Color.BLACK);
        help.addActionListener(e -> {OpenHelp();});
        constraints.gridx = 0;
        constraints.gridy = maxJ/2;
        MainPanel.add(help,constraints);
        
        //close button
        close.setBackground(Color.WHITE);
        close.setForeground(Color.BLACK);
        close.addActionListener(e -> {Close();});
        constraints.gridx = maxI+1;
        constraints.gridy = maxJ/2;
        MainPanel.add(close,constraints);

        //turno
        constraints.gridx = 0;
        constraints.gridy = 0;
        MainPanel.add(turno,constraints);
        
        
        //FRAME OPTIONS
        this.setResizable(false);
        add(MainPanel);
        setSize(800, 600);
        pack();
        setVisible(true);
    }
    
    public void MovePlayer(BoardPosition origin, BoardPosition destination)
    {
    	//gamelogic.Move(origin,destination);
    }
    
    public void Close()
    {
    	setVisible(false);
    	System.out.println("Termina partita");
    	Thread.currentThread().interrupt();
    }
    
    public void OpenHelp()
    {
    	System.out.println("No");
    }
}