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
				dialogsave(true);
				break;

			case "Charger La Partie":
				dialogsave(false);
				break;
			case "Relâcher un objet":
				String[] choix = { "Alcool", "Goodies", "Clé", "Eau" };
				int reponse = JOptionPane.showOptionDialog(this.dongeon.getFrame(), "Quel objet voulez-vous jeter ?",
						"Déposer objet", JOptionPane.CLOSED_OPTION, JOptionPane.QUESTION_MESSAGE, null, choix,
						choix[0]);
				this.dongeon.jeter(reponse, null);
		}
	}

	public void dialogsave(boolean s) {

		JDialog saveFrame = new JDialog(this.dongeon.getFrame(), "Save/Load", Dialog.ModalityType.DOCUMENT_MODAL);
		JLabel panelsave = new JLabel("Choisissez l'emplacement de sauvegarde");
		panelsave.setHorizontalAlignment(JLabel.CENTER);
		panelsave.setFont(new Font("Times New Roman", Font.PLAIN, 40));
		if (!s) {
			panelsave.setText("Choisissez l'emplacement de chargement");
		}
		saveFrame.add(panelsave, BorderLayout.NORTH);
		JPanel slotspanel = new JPanel();
		if (!s)slotspanel.setBackground(new Color(255, 81, 69));
		else slotspanel.setBackground(new Color(86, 192, 245));
		JLabel[] items = new JLabel[3];
		GridLayout grid = new GridLayout(3, 1);
		grid.setHgap(5);
		grid.setVgap(2);
		slotspanel.setLayout(grid);
		for (int i = 0; i < items.length; i++) {
			items[i] = new JLabel("Emplacement de sauvegarde n°" + i);
			items[i].setName("Sauvegarde n°" + i);
			items[i].setBorder(BorderFactory.createEtchedBorder());
			items[i].setFont(new Font("Arial", Font.BOLD, 27));
			items[i].setHorizontalAlignment(JLabel.CENTER);
			slotspanel.add(items[i]);
			items[i].addMouseListener(new SaveListener(s));
		}
		saveFrame.add(slotspanel, BorderLayout.CENTER);
		saveFrame.setLocation(200, 300);
		saveFrame.setSize(1000, 600);
		saveFrame.setResizable(false);
		saveFrame.setVisible(true);

	}

}