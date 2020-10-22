package fr.iutfbleau.projetIHM2020FI2.test_Costa;

import fr.iutfbleau.projetIHM2020FI2.API.*;
import fr.iutfbleau.projetIHM2020FI2.MNP.*;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame{
	/**
     *
     */
    private static final long serialVersionUID = 1L;
    CardLayout cartes = new CardLayout();
    JPanel panel1 = new JPanel(cartes);
	JPanel panel2 = new JPanel(new GridLayout(10,1));
	JPanel panel3 = new JPanel(new BorderLayout());
    JPanel panel4 = new JPanel(new GridLayout(3,3));


    public MainFrame()
    {
        Dimension d = new Dimension(1600, 900);
		this.setSize(d);
		this.setTitle("Game name to be determined");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setMinimumSize(d);
		this.setLocation(100, 100);
        this.setLayout(new GridBagLayout());

       
        //Creation des Border pour pouvoir voir la taille exact des panneaux
        this.panel1.setBorder(BorderFactory.createEtchedBorder());
        System.out.println(this.panel1.getSize());

        this.panel2.setBorder(BorderFactory.createEtchedBorder());

        this.panel3.setBorder(BorderFactory.createEtchedBorder());

        this.panel4.setBorder(BorderFactory.createEtchedBorder());

        //Ici c'est ou on fait en sorte que les panneux ont leurs positions correct
        this.getContentPane().add(this.panel1,  
        new GridBagConstraints(0, 0, 2, 2, 5.0, 2.0, GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 0, 0));
        
        this.getContentPane().add(this.panel2,  
        new GridBagConstraints(2, 0, 1, 2, 2.0, 2.0, GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 0, 0));
		
		//deuxieme ligne
        this.getContentPane().add(this.panel3,  
        new GridBagConstraints(0, 2, 2, 1, 5.0, 1.0, GridBagConstraints.WEST, GridBagConstraints.BOTH,new Insets(2, 2, 2, 2), 0, 0));
        
        this.getContentPane().add(this.panel4,  
        new GridBagConstraints(2, 2, 1, 1, 2.0, 1.0, GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 0, 0));

		//new GridBagConstraints(columnNumber, rowNumber, columnSpan, rowSpan, columnWeigth, rowWeigth, alignment, fillType, insets, padX, pady);
		

        //Mise en place du CardLayout en haut à gauche


        //Mise en place des boutons d'interaction
		JButton up = new JButton("up");
		JButton down = new JButton("down");
		JButton left = new JButton("left");
		JButton right = new JButton("right");
        JButton middle = new JButton("middle");

        ButtonListener listen = new ButtonListener();
        up.addActionListener(listen);
        down.addActionListener(listen);
        left.addActionListener(listen);
        right.addActionListener(listen);
        middle.addActionListener(listen);
        
        JLabel empty;

        for(int row = 0; row < 3;row++)
        {
            for(int col = 0; col < 3;col++)
            {
                empty = new JLabel("");
                if(row == 0 && col == 1)
                {
                    panel4.add(up);
                }else if (row == 1 && col == 0)
                {
                    panel4.add(left);
                }else if (row == 1 && col == 1)
                {
                    panel4.add(middle);
                }else if (row == 1 && col == 2)
                {
                    panel4.add(right);
                }
                else if (row == 2 && col == 1)
                {
                    panel4.add(down);
                }
                else
                {
                    panel4.add(empty);
                }   
            }
        } 
        Inventory inv = new Inventory(this);  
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
}