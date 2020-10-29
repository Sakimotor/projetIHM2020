package fr.iutfbleau.projetIHM2020FI2.ToWork;

import  java.awt.event.*;

import fr.iutfbleau.projetIHM2020FI2.API.*;
import fr.iutfbleau.projetIHM2020FI2.MNP.*;

public class ButtonListener implements ActionListener {
	private DongeonCreator dongeon;

	public ButtonListener(DongeonCreator d)
	{
		this.dongeon = d;
	}

	public void actionPerformed(ActionEvent e) {
		String nom = e.getActionCommand();
		switch(nom){
			case "up": System.out.println("up");
			if(dongeon.getCurrentPiece().getPassage(Direction.NORD) != null)
			{
				
			}
			break;

			case "down": System.out.println("down");
			break;

			case "left": System.out.println("left");
			break;

			case "right": System.out.println("right");
			break;

			case "middle": System.out.println(dongeon.getCurrentPiece().getDescription());
			break;
		}
	}
}


