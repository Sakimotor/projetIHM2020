package fr.iutfbleau.projetIHM2020FI2.test_Costa;

import fr.iutfbleau.projetIHM2020FI2.API.*;
import fr.iutfbleau.projetIHM2020FI2.MNP.*;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame{
	JPanel panel1 = new JPanel(new BorderLayout());
	JPanel panel2 = new JPanel(new BorderLayout());
	JPanel panel3 = new JPanel(new BorderLayout());
    JPanel panel4 = new JPanel(new BorderLayout());

    public MainFrame()
    {
        Dimension d = new Dimension(1600, 900);
		this.setSize(d);
		this.setTitle("Game name to be determined");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setMinimumSize(d);
		this.setLocation(100, 100);
        this.setLayout(new GridBagLayout());
       
        //Setup some test panel with labels
        this.panel1.setBorder(BorderFactory.createEtchedBorder());

        this.panel2.setBorder(BorderFactory.createEtchedBorder());

        this.panel3.setBorder(BorderFactory.createEtchedBorder());

        this.panel4.setBorder(BorderFactory.createEtchedBorder());

        //Here goes the interesting code
        this.getContentPane().add(this.panel1,  
        new GridBagConstraints(0, 0, 2, 2, 5.0, 2.0, GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 0, 0));
        
        this.getContentPane().add(this.panel2,  
        new GridBagConstraints(2, 0, 1, 2, 2.0, 2.0, GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 0, 0));
        
        this.getContentPane().add(this.panel3,  
        new GridBagConstraints(0, 2, 2, 1, 5.0, 1.0, GridBagConstraints.WEST, GridBagConstraints.BOTH,new Insets(2, 2, 2, 2), 0, 0));
        
        //next row
        this.getContentPane().add(this.panel4,  
        new GridBagConstraints(2, 2, 1, 1, 2.0, 1.0, GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 0, 0));

        //new GridBagConstraints(columnNumber, rowNumber, columnSpan, rowSpan, columnWeigth, rowWeigth, alignment, fillType, insets, padX, pady);

        JButton up = new BasicArrowButton(BasicArrowButton.EAST);

    }

    JPanel getPanelTopLeft()
    {
    	return this.panel1;
    }
    JPanel getPanelTopRight()
    {
    	return this.panel2;
    }
    JPanel getPanelBottomLeft()
    {
    	return this.panel3;
    }
    JPanel getPanelBottomRight()
    {
    	return this.panel4;
    }
    void replacePanel(JPanel panel,int i)
    {
    	switch(i) {

    		case 1 : 
	    		this.remove(this.panel1); 
	    		this.panel1=panel;
	    		this.getContentPane().add(this.panel1,  
        		new GridBagConstraints(0, 0, 2, 2, 5.0, 2.0, GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 0, 0));
                this.panel1.setBorder(BorderFactory.createEtchedBorder());
        		validate();
	    		break;

    		case 2 : 
    			this.remove(this.panel2); 
	    		this.panel2=panel; 
	    		this.getContentPane().add(this.panel2,  
        		new GridBagConstraints(0, 0, 2, 2, 5.0, 2.0, GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 0, 0));
                this.panel2.setBorder(BorderFactory.createEtchedBorder());
        		validate();
	    		break;

    		case 3 : 
    			this.remove(this.panel3); 
	    		this.panel3=panel; 
	    		this.getContentPane().add(this.panel3,  
        		new GridBagConstraints(0, 0, 2, 2, 5.0, 2.0, GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 0, 0));
                this.panel3.setBorder(BorderFactory.createEtchedBorder());
        		validate();
	    		break;

    		case 4 : 
    			this.remove(this.panel4); 
	    		this.panel4=panel; 
	    		this.getContentPane().add(this.panel4,  
        		new GridBagConstraints(0, 0, 2, 2, 5.0, 2.0, GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 0, 0));
                this.panel4.setBorder(BorderFactory.createEtchedBorder());
        		validate();
	    		break;
    	}



        

        
    }
}