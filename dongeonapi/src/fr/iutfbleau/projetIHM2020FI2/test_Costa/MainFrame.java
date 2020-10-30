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


    public MainFrame(DongeonCreator dongeon)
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
        this.panel1.setLayout(cartes);

        Dimension d = this.panel1.getSize();
                this.panel1.setPreferredSize(new Dimension(1200, 600));
                String directory = "src/images/";
        File dir = new File(directory);
        String[] img = dir.list();
        String[] images = new String[img.length];
        int k = 0;
        for (int l = 0; l < img.length; l++) {

            if (img[l].endsWith(".png")) {
                images[k] = img[l];
                k = k + 1;
            }  

        }
        for (int i = 0; i < images.length; i++) {
            if (images[i] != null) {
            
        ImageIcon image = controller.addImage(directory + images[i], d.getWidth(), d.getHeight());
        //ImageIcon image = new ImageIcon(directory + images[i]);
        this.panel1.add(new JLabel(image), BorderLayout.CENTER);
        System.out.println(directory + images[i]);
        d = this.panel1.getSize();
        System.out.println(d.getWidth());
        System.out.println(d.getHeight());   
        this.panel1.setBackground(Color.red);
    }
    }
        cartes.first(this.panel1);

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

        Inventory inv = new Inventory(this);  
        ButtonPanel buttons = new ButtonPanel(this,dongeon);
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