package fr.iutfbleau.projetIHM2020FI2.ToWork;

import java.awt.event.*;
import java.awt.*;

import javax.swing.*;

import fr.iutfbleau.projetIHM2020FI2.API.*;

/*
* Classe qui gère l'interaction du joueur avec les boutons d'action
*/
public class ButtonListener implements ActionListener {
	private DongeonCreator dongeon;

	public ButtonListener(DongeonCreator d)
	{
		this.dongeon = d;
	}

	
	/** 
	 * @param e
	 */
	public void actionPerformed(ActionEvent e) {
		String nom = e.getActionCommand();
		Passage p = dongeon.getCurrentPiece().getPassage(Direction.NORD);
		switch(nom){
			case "Haut":
			p = dongeon.getCurrentPiece().getPassage(Direction.NORD);
			if( p != null && p.agir(null))
			{
				this.dongeon.getFrame().logJeu("Le joueur ouvre la porte au nord.");

				this.dongeon.setPiece(p);
			}
			else this.dongeon.getFrame().logJeu("Porte du nord inexistante.");
			break;

			case "Bas": 
			 p = dongeon.getCurrentPiece().getPassage(Direction.SUD);
			if( p != null && p.agir(null))
			{
				this.dongeon.getFrame().logJeu("Le joueur ouvre la porte au sud.");

				this.dongeon.setPiece(p);
			}
			else this.dongeon.getFrame().logJeu("Porte du sud inexistante.");
			break;

			case "Gauche": 
			 p = dongeon.getCurrentPiece().getPassage(Direction.OUEST);
			if( p != null && p.agir(null))
			{
				this.dongeon.getFrame().logJeu("Le joueur ouvre la porte à l'ouest.");

				this.dongeon.setPiece(p);
			}
			else this.dongeon.getFrame().logJeu("Porte de l'ouest inexistante.");
			break;

			case "Droite": 
			 p = dongeon.getCurrentPiece().getPassage(Direction.EST);
			if( p != null && p.agir(null))
			{
				this.dongeon.getFrame().logJeu("Le joueur ouvre la porte à l'est.");

				this.dongeon.setPiece(p);
			}
			else this.dongeon.getFrame().logJeu("Porte de l'est inexistante.");
			break;

			case "Ramasser": 
				this.dongeon.ramasserObjet();
			break;

			case "Afficher la Carte":
			MapFrame map = this.dongeon.getMap();
			JDialog  fenetre = new JDialog(this.dongeon.getFrame(), "Map", Dialog.ModalityType.DOCUMENT_MODAL);
			fenetre.setLocation(200, 300);
			fenetre.add(map);
			fenetre.setSize(1000, 600);
			fenetre.setResizable(false);
			fenetre.setVisible(true);
			break;
			case "Sauvegarder La Partie":
			JOptionPane.showMessageDialog( this.dongeon.getFrame(),
			"Cette fonction n'a pas encore été developpée !","A faire", JOptionPane.ERROR_MESSAGE);
			break;
			case "Charger La Partie":
			JOptionPane.showMessageDialog( this.dongeon.getFrame(),
			"Cette fonction n'a pas encore été developpée !","A faire", JOptionPane.ERROR_MESSAGE);
			break;
		}
	}




}