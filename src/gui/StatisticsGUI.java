package gui;

import java.awt.Color;
import profile.HistoryImpl;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

//import com.oracle.jrockit.jfr.Transition;

import settings.Translations;

public class StatisticsGUI extends JFrame{

	private static final long serialVersionUID = 1L;

	private JButton close = new JButton("Close");
	private JLabel title = new JLabel("\"<html><font color='yellow'>Statistics</font><font color='red'></font>\"");
	private JButton showHistory = new JButton("show history");
	
	public StatisticsGUI() {
		super("java chess"); //chiama costruttore di base
		
		//MAIN PANEL SETUP
		JPanel MainPanel = new JPanel(new GridBagLayout());
		MainPanel.setBorder(BorderFactory.createTitledBorder(
				BorderFactory.createEtchedBorder(),"<html><font color='white'>Statistics"));
		GridBagConstraints constraints = new GridBagConstraints();
		MainPanel.setOpaque(true);
		MainPanel.setBackground(Color.GRAY);
		MainPanel.setForeground(Color.BLACK);
		
		constraints.anchor = GridBagConstraints.CENTER;
		constraints.insets = new Insets(10, 10, 10, 10);
		
		//TITLE
		constraints.gridx = 0;
		constraints.gridy = 0;
		new TextToTranslationJLabel(title, "statistics");
		MainPanel.add(title,constraints);
		title.setForeground(Color.white);
		
		//CLOSE BUTTON
		close.addActionListener(e->{CloseStatistics();});
		new TextToTranslationJButton(close, "close");
		constraints.gridx = 0;
		constraints.gridy = 5;
		close.setBackground(Color.WHITE);
		close.setForeground(Color.BLACK);
		MainPanel.add(close,constraints);
		
		//FRAME OPTIONS
        this.setResizable(false);
        add(MainPanel);
        setSize(800, 600);
        pack();
        setVisible(true);
		
		//SHOW HISTORY
		showHistory.addActionListener(e -> {ShowHistory();});
		new TextToTranslationJButton(showHistory,"History");
		constraints.gridx = 0;
		constraints.gridy = 4;
		showHistory.setBackground(Color.WHITE);
		showHistory.setForeground(Color.BLACK);
		MainPanel.add(showHistory,constraints);
		showHistory.setSelected(true); //CONTROLLARE PERCHE' IL BOTTONE RIMANE BLU 
//		
//		//SHOW RANKING
//		showRanking.addActionListener(e -> {ShowHistory(showHistory.isSelected());});
//		//new TextToTranslationJCheckBox(showRanking,"Ranking");
//		constraints.gridx = 0;
//		constraints.gridy = 4;
//		showRanking.setBackground(Color.WHITE);
//		showRanking.setForeground(Color.BLACK);
//		MainPanel.add(showRanking,constraints);
//		showRanking.setSelected(true); //MUST OPEN METHOD ShowRanking
//		
	}
	
	private void ShowHistory() {
		//TODO robe
		HistoryImpl hist = new HistoryImpl();
		System.out.println(hist);
	}
	
	private void CloseStatistics() {
		setVisible(false);
	}
}
