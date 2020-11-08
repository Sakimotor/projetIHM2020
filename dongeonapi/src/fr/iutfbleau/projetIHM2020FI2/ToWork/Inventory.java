package fr.iutfbleau.projetIHM2020FI2.ToWork;

import java.awt.Dimension;

import javax.swing.*;

import fr.iutfbleau.projetIHM2020FI2.API.*;
import fr.iutfbleau.projetIHM2020FI2.MNP.*;

public class Inventory{
	public MainFrame frame;
	public Inventory(MainFrame f)
	{
		this.frame = f;
        JPanel panel = frame.getPanelTopRight();
        JLabel[] items = new JLabel[10];
        int i = 0;
        String text = "";
        TrucFactory usineTruc = new TrucFactoryNP();
        
        for (i=0;i<10 ;i++ ) {
            items[i] = new JLabel("Objet n°" + i);
            items[i].setName("obj"+i);
            items[i].setBorder(BorderFactory.createEtchedBorder());
        }

        for (i=0;i<10 ;i++) {
            panel.add(items[i]);
            items[i].addMouseListener(new InventoryListener());
        }
	}
}