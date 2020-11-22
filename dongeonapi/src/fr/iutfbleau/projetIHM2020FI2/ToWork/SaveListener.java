package fr.iutfbleau.projetIHM2020FI2.ToWork;

import java.awt.event.*;
import javax.swing.*;
import fr.iutfbleau.projetIHM2020FI2.API.*;
import fr.iutfbleau.projetIHM2020FI2.MP.*;

/*
* Classe qui gère l'interaction du joueur avec le menu de sauvegarde/chargement
*/
public class SaveListener implements MouseListener {
    private DongeonCreator dongeon;
    private SaveGame save;
	public SaveListener(DongeonCreator d) {
        this.dongeon = d;
    }

	/**
	 * @param e
	 */
	public void mouseClicked(MouseEvent e) {
        String nom = ((JLabel) e.getSource()).getName();
        switch (nom) {
            case "Sauvegarde n°1":
            this.save = new SaveGame(dongeon, 1);
            break;
            case "Sauvegarde n°2":
            this.save = new SaveGame(dongeon, 2);
            break;
            case "Sauvegarde n°3":
            this.save = new SaveGame(dongeon, 3);
            break;

        }   
    }

    @Override
    public void mousePressed(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseReleased(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub

    }
}