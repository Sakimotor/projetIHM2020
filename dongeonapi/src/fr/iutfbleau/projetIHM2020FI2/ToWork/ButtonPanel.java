package fr.iutfbleau.projetIHM2020FI2.ToWork;

import javax.swing.*;
import java.awt.*;

/*
* Classe qui s'occupe spécifiquement du (premier ?) panneau d'interaction
*/
public class ButtonPanel{
	private MainFrame frame;
	public ButtonPanel(MainFrame f, DongeonCreator d)
	{
		this.frame = f;

		JPanel buttonPanel = frame.getPanelBottomRight();
		GridLayout gl = new GridLayout(3,3);
		gl.setHgap(5); // 5 pixels d'espace entre les colonnes (H comme Horizontal)
        gl.setVgap(5); // 5 pixels d'espace entre les lignes (V comme Vertical)
		buttonPanel.setLayout(gl);
		//Mise en place des boutons d'interaction
		JButton up = new JButton("Devant");
		up.setFocusPainted(false);
		up.setBackground(Color.BLACK);
		up.setForeground(Color.WHITE);
		JButton down = new JButton("Se Retourner");
		down.setFocusPainted(false);
		down.setBackground(Color.BLACK);
		down.setForeground(Color.WHITE);
		JButton left = new JButton("Gauche");
		left.setFocusPainted(false);
		left.setBackground(Color.BLACK);
		left.setForeground(Color.WHITE);
		JButton right = new JButton("Droite");
		right.setFocusPainted(false);
		right.setBackground(Color.BLACK);
		right.setForeground(Color.WHITE);
		JButton middle = new JButton("Inspecter");
		middle.setFocusPainted(false);
		middle.setBackground(Color.BLACK);
		middle.setForeground(Color.WHITE);
		

		ButtonListener listen = new ButtonListener(d);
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
					buttonPanel.add(up);
				}else if (row == 1 && col == 0)
				{
					buttonPanel.add(left);
				}else if (row == 1 && col == 1)
				{
					buttonPanel.add(middle);
				}else if (row == 1 && col == 2)
				{
					buttonPanel.add(right);
				}
				else if (row == 2 && col == 1)
				{
					buttonPanel.add(down);
				}
				else
				{
					buttonPanel.add(empty);
				}   
			}
		} 
	}
}