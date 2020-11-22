package fr.iutfbleau.projetIHM2020FI2.ToWork;

import java.awt.event.*;
import java.awt.*;

import javax.swing.*;

import fr.iutfbleau.projetIHM2020FI2.API.*;
import fr.iutfbleau.projetIHM2020FI2.MP.*;

/*
* Classe qui gère l'interaction du joueur avec les boutons d'action
*/
public class ButtonListener implements ActionListener {
	private DongeonCreator dongeon;

	public ButtonListener(DongeonCreator d) {
		this.dongeon = d;
	}

	/**
	 * @param e
	 */
	public void actionPerformed(ActionEvent e) {
		String nom = e.getActionCommand();
		Passage p = dongeon.getCurrentPiece().getPassage(dongeon.getDirection());
		switch (nom) {
			case "Devant":
				if (p != null) {
					if (p.getEtatPassage() != EtatPassage.LOCKED && p.agir(null)) {
						this.dongeon.getFrame().logJeu("Le joueur ouvre la porte devant lui.");

						this.dongeon.setPiece(p);
					} else {
						int reponse = JOptionPane.showConfirmDialog(this.dongeon.getFrame(),
								"Passage verrouillé. Utiliser une clé?", "Ouvrir passage", JOptionPane.YES_NO_OPTION);
						if (reponse == 0) {
							this.dongeon.jeter(2, p);
						}

					}
				} else
					this.dongeon.getFrame().logJeu("Porte inexistante.");
				break;

			case "Se Retourner":
				this.dongeon.retourner();
				this.dongeon.getFrame().logJeu("Le joueur se retourne.");
				break;

			case "Gauche":
				this.dongeon.gauche();
				this.dongeon.getFrame().logJeu("Le joueur tourne à gauche.");
				break;

			case "Droite":
				this.dongeon.droite();
				this.dongeon.getFrame().logJeu("Le joueur tourne à droite.");
				break;

			case "Inspecter":
				this.dongeon.ramasserObjet();
				break;

			case "Afficher la Carte":
				MapFrame map = this.dongeon.getMap();
				JDialog fenetre = new JDialog(this.dongeon.getFrame(), "Map", Dialog.ModalityType.DOCUMENT_MODAL);
				fenetre.setLocation(200, 300);
				fenetre.add(map);
				fenetre.setSize(1000, 600);
				fenetre.setResizable(false);
				fenetre.setVisible(true);
				break;
			case "Sauvegarder La Partie":
				JOptionPane.showMessageDialog(this.dongeon.getFrame(), "Cette fonction n'a pas encore été developpée !",
						"A faire", JOptionPane.ERROR_MESSAGE);
				break;
			case "Charger La Partie":
				JOptionPane.showMessageDialog(this.dongeon.getFrame(), "Cette fonction n'a pas encore été developpée !",
						"A faire", JOptionPane.ERROR_MESSAGE);
				break;
			case "Relâcher un objet":
				String[] choix = { "Alcool", "Goodies", "Clé", "Eau" };
				int reponse = JOptionPane.showOptionDialog(this.dongeon.getFrame(), "Quel objet voulez-vous jeter ?",
						"Déposer objet", JOptionPane.CLOSED_OPTION, JOptionPane.QUESTION_MESSAGE, null, choix,
						choix[0]);
				this.dongeon.jeter(reponse, null);
		}
	}

}