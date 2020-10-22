package fr.iutfbleau.projetIHM2020FI2.test_Costa;

import javax.swing.*;
import java.awt.*;
import java.io.File;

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

        for (i=0;i<10 ;i++ ) {
            items[i] = new JLabel("text");
            items[i].setBorder(BorderFactory.createEtchedBorder());
        }

        for (i=0;i<10 ;i++) {
            panel.add(items[i]);
        }
	}
}