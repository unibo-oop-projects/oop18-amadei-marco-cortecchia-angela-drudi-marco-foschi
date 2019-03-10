package gui;

//classe da rifare bene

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
	private JButton bl = new JButton("l");
    private JButton br = new JButton("r");
    private JComboBox<String> box;
    
    String combo="";
    
    String []possibleCombos=new String[] {"l,l,l,l,l","r,r,r","l,r,l,r"};
    
    public MenuGUI(){
        super("Java Chess");
    	
        //scroll down select
        box = new JComboBox<>();
        for (String s:possibleCombos)
        	box.addItem(s);

        ActionListener al = new ActionListener(){

            @Override
            public void actionPerformed(ActionEvent e) {
                @SuppressWarnings("rawtypes")
                String item = ((String)((JComboBox)e.getSource()).getSelectedItem());
                reset();
            }
        };
        
        box.addActionListener(al);
        
        //buttons
        bl.addActionListener(e -> {addClick(bl.getText());});
        br.addActionListener(e -> {addClick(br.getText());});
        
        //label
        JLabel label1 = new JLabel("<html><font color='yellow'>Java Chess</font><font color='red'> - Unibo edition</font>");
        
        //creazione panel
        JPanel MainPanel = new JPanel(new GridBagLayout());
        MainPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createEtchedBorder(), "<html><font color='white'>Main Menu"));
        GridBagConstraints constraints = new GridBagConstraints();
        MainPanel.setOpaque(true);
        MainPanel.setBackground(Color.BLACK);
        constraints.anchor = GridBagConstraints.WEST;
        constraints.insets = new Insets(10, 10, 10, 10);
        
        //add robe

        constraints.gridx = 1;
        constraints.gridy = 0;
        MainPanel.add(label1,constraints);

        constraints.gridx = 1;
        constraints.gridy = 1;
        MainPanel.add(box,constraints);

        constraints.gridx = 0;
        constraints.gridy = 2;
        MainPanel.add(bl,constraints);

        constraints.gridx = 2;
        constraints.gridy = 2;
        MainPanel.add(br,constraints);


        //FRAME OPTIONS
        add(MainPanel);
        setSize(800, 600);
        pack();
        setVisible(true);
    }
    
    public void reset()
    {
    	System.out.println("combo resetted!");
    	combo="";
    }
    
    public void addClick(String value)
    {
    	combo+=combo.length()==0?value: ","+value;
    	if (box.getSelectedItem().toString().contains(combo))
    	{
        	System.out.println("Pressed "+value+"; new combo is: "+combo);
    		if(box.getSelectedItem().toString().compareTo(combo)==0)
    		{
    	    	System.out.println("Valid combo!");
    			System.exit(0);
    		}
    	}
    	else
    		reset();
    	
    }

}
