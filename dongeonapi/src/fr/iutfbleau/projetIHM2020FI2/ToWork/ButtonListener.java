package fr.iutfbleau.projetIHM2020FI2.ToWork;

import java.awt.event.*;
import java.awt.*;

import javax.swing.*;

import fr.iutfbleau.projetIHM2020FI2.API.*;

public class ButtonListener implements ActionListener {
	private DongeonCreator dongeon;

	public ButtonListener(DongeonCreator d)
	{
		this.dongeon = d;
	}

	public void actionPerformed(ActionEvent e) {
		String nom = e.getActionCommand();
		Passage p = dongeon.getCurrentPiece().getPassage(Direction.NORD);
		String info = dongeon.getCurrentPiece().getDescription();
		switch(nom){
			case "up":
			p = dongeon.getCurrentPiece().getPassage(Direction.NORD);
			if( p != null && p.agir(null))
			{
				this.dongeon.getFrame().logJeu("Le joueur ouvre la porte au nord.");

				this.dongeon.setPiece(p);
			}
			else this.dongeon.getFrame().logJeu("Porte du nord verrouillée.");
			break;

			case "down": 
			 p = dongeon.getCurrentPiece().getPassage(Direction.SUD);
			if( p != null && p.agir(null))
			{
				this.dongeon.getFrame().logJeu("Le joueur ouvre la porte au sud.");

				this.dongeon.setPiece(p);
			}
			else this.dongeon.getFrame().logJeu("Porte du sud verrouillée.");
			break;

			case "left": 
			 p = dongeon.getCurrentPiece().getPassage(Direction.OUEST);
			if( p != null && p.agir(null))
			{
				this.dongeon.getFrame().logJeu("Le joueur ouvre la porte à l'ouest.");

				this.dongeon.setPiece(p);
			}
			else this.dongeon.getFrame().logJeu("Porte de l'ouest verrouillée.");
			break;

			case "right": 
			 p = dongeon.getCurrentPiece().getPassage(Direction.EST);
			if( p != null && p.agir(null))
			{
				this.dongeon.getFrame().logJeu("Le joueur ouvre la porte à l'est.");

				this.dongeon.setPiece(p);
			}
			else this.dongeon.getFrame().logJeu("Porte de l'est verrouillée.");
			break;

			case "middle": 
			this.dongeon.getFrame().logJeu(info + "");
			break;

			case "MAP":
			MapFrame map = this.dongeon.getMap();
			JDialog  fenetre = new JDialog(this.dongeon.getFrame(), "Map", Dialog.ModalityType.DOCUMENT_MODAL);
			fenetre.setLocation(200, 300);
			fenetre.add(map);
			fenetre.setSize(1000, 600);
			fenetre.setResizable(false);
			fenetre.setVisible(true);
		}
	}




}