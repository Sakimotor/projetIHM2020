package fr.iutfbleau.projetIHM2020FI2.test_Costa;

import fr.iutfbleau.projetIHM2020FI2.API.*;
import fr.iutfbleau.projetIHM2020FI2.MNP.*;

import javax.swing.*;
import java.awt.*;

public class Panel3{
	private JFrame frame;
	public Panel3(MainFrame f)
	{
		this.frame = f;

		JPanel buttonPanel = frame.getPanelTopRight();
		buttonPanel.setLayout(new GridLayout(10,1));

		
	}
}