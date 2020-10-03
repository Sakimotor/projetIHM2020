package fr.iutfbleau.projetIHM2020FI2.test_Costa;
import fr.iutfbleau.projetIHM2020FI2.API.*;
import fr.iutfbleau.projetIHM2020FI2.MNP.*;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame{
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
        JPanel panel1 = new JPanel(new BorderLayout());
        panel1.setBorder(BorderFactory.createEtchedBorder());
        JLabel label1 =  new JLabel("Panel 1");
        label1.setHorizontalAlignment(SwingConstants.CENTER);
        panel1.add(label1,BorderLayout.CENTER);

        JPanel panel2 = new JPanel(new BorderLayout());
        panel2.setBorder(BorderFactory.createEtchedBorder());
        JLabel label2 =  new JLabel("Panel 2");
        label2.setHorizontalAlignment(SwingConstants.CENTER);
        panel2.add(label2,BorderLayout.CENTER);

        JPanel panel3 = new JPanel(new BorderLayout());
        panel3.setBorder(BorderFactory.createEtchedBorder());
        JLabel label3 =  new JLabel("Panel 3");
        label3.setHorizontalAlignment(SwingConstants.CENTER);
        panel3.add(label3,BorderLayout.CENTER);

        JPanel panel4 = new JPanel(new BorderLayout());
        panel4.setBorder(BorderFactory.createEtchedBorder());
        JLabel label4 =  new JLabel("Panel 4");
        label4.setHorizontalAlignment(SwingConstants.CENTER);
        panel4.add(label4,BorderLayout.CENTER);

        //Here goes the interesting code
        this.getContentPane().add(panel1,  
        new GridBagConstraints(0, 0, 2, 2, 5.0, 2.0, GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 0, 0));
        
        this.getContentPane().add(panel2,  
        new GridBagConstraints(2, 0, 1, 2, 2.0, 2.0, GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 0, 0));
        
        this.getContentPane().add(panel3,  
        new GridBagConstraints(0, 2, 2, 1, 5.0, 1.0, GridBagConstraints.WEST, GridBagConstraints.BOTH,new Insets(2, 2, 2, 2), 0, 0));
        
        //next row
        this.getContentPane().add(panel4,  
        new GridBagConstraints(2, 2, 1, 1, 2.0, 1.0, GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 0, 0));

        //new GridBagConstraints(columnNumber, rowNumber, columnSpan, rowSpan, columnWeigth, rowWeigth, alignment, fillType, insets, padX, pady);

        DessinWire dessin = new DessinWire(panel1);
        panel1.add(dessin);
        Keyboard clavier = new Keyboard(dessin, dessin.getDirection());
        // souris = new Mouse(dessin, dessin.getDirection());
        panel1.addKeyListener(clavier);
        // panel1.addMouseMotionListener(souris);
        panel1.setVisible(true);
    }
}
