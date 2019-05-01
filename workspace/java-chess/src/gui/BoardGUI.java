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
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.net.URL;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;

import board.BoardPosition;
//import player.PlayerColor;

public class BoardGUI extends JFrame
{
	//GameLogic gamelogic; 
    
    //bottoni
	private static final long serialVersionUID = 1L;
    private JButton[][] celle;
    private JButton help=new JButton("Help");
    private JButton close=new JButton("Close");
    private JLabel turno = new JLabel("<html><font color='yellow'>Turno</font><font color='red'><br>Player 1");
    
    private BoardPosition lastSelectedCell=null;
    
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
        		celle[i][j].addActionListener(e -> {onCellPressed(findButton( e.getSource() ));});
        		setCellColor(i,j);
        		celle[i][j].setPreferredSize(new Dimension(40, 40));
        		celle[i][j].setSize(40, 40);
                constraints.gridx = i;
                constraints.gridy = j;
                celle[i][j].setBorder(null);
                board.add(celle[i][j],constraints);
                celle[i][j].setIcon(null);
                
        	}
        }
        constraints.gridx = 1;
        constraints.gridy = 0;
        MainPanel.add(board,constraints);

        //help button
        help.setBackground(Color.WHITE);
        help.setForeground(Color.BLACK);
        help.addActionListener(e -> {openHelp();});
        constraints.gridx = 0;
        constraints.gridy = maxJ/2;
        MainPanel.add(help,constraints);
        
        //close button
        close.setBackground(Color.WHITE);
        close.setForeground(Color.BLACK);
        close.addActionListener(e -> {close();});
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
    
    private void close()
    {
    	setVisible(false);
    	System.out.println("Termina partita");
    	Thread.currentThread().interrupt();
    }
    
    private void setCellColor(int x, int y)
    {
    	if (((x*8+y)+(x%2))%2==0)
    	{
			celle[x][y].setBackground(Color.WHITE);
			celle[x][y].setForeground(Color.BLACK);
    	}
    	else
    	{
			celle[x][y].setBackground(Color.BLACK);
			celle[x][y].setForeground(Color.WHITE);
    	}
    }
    
    private BoardPosition findButton(Object c) {
        for (int x = 0; x < celle.length; x++) {
            for (int y = 0; y < celle[0].length; y++) {
                if (c.equals(celle[x][y])) {
                    return new BoardPosition(x,y);
                }
            }
        }
		return null;
    }
    
    private void openHelp()
    {
    	System.out.println("No");
    }
    
    private void onCellPressed(BoardPosition bPosition)
    {
    	int x=bPosition.getX();
    	int y=bPosition.getY();
    	if (lastSelectedCell==null)
    	{
    		lastSelectedCell=new BoardPosition(x,y);
    		celle[x][y].setBackground(Color.RED);
    		celle[x][y].setForeground(Color.WHITE);
        	//gamelogic.Move(origin,destination);
    	}
    	else
    	{
    		System.out.println("METTERE QUI CHE FA MOSSA CHIAMANDO GAME LOGIC");
    		setCellColor(lastSelectedCell.getX(),lastSelectedCell.getY());
    		lastSelectedCell=null;
    	}
    }
    
    
    private ImageIcon getSprite(String spritename)
    {
        ImageIcon image=new ImageIcon();
        try {
			BufferedImage bufferedImage = ImageIO.read(new File(getCurrentSpritePackPath(spritename)));
			image =new ImageIcon(bufferedImage);
			System.out.println(image.getIconHeight());

		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
        return image;
    }
    private String getCurrentSpritePackPath(String spriteName)
    {
    	return getClass().getResource("../resources/sprites/packs/"+"standard/"+spriteName).getFile();
    }
}