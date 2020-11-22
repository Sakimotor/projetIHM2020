package fr.iutfbleau.projetIHM2020FI2.ToWork;

import java.awt.event.*;

import javax.swing.*;
import javax.swing.event.MouseInputListener;

import fr.iutfbleau.projetIHM2020FI2.API.*;

/*
* Classe qui gère l'interaction du joueur avec le menu de sauvegarde/chargement
*/
public class SaveListener implements MouseInputListener {
    private boolean issaving;
	public SaveListener(boolean save) {
		this.issaving = save;
    }

	/**
	 * @param e
	 */
	public void mouseClicked(MouseEvent e) {
        String nom = ((JLabel) e.getSource()).getName();
        if (issaving) {
        switch (nom) {
            case "Sauvegarde n°1":
            break;
            case "Sauvegarde n°2":
            break;
            case "Sauvegarde n°3":
            break;

    }
}
else {
    switch (nom) {
        case "Sauvegarde n°1":
        break;
        case "Sauvegarde n°2":
        break;
        case "Sauvegarde n°3":
        break;

}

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

@Override
public void mouseDragged(MouseEvent e) {
    // TODO Auto-generated method stub

}

@Override
public void mouseMoved(MouseEvent e) {
    // TODO Auto-generated method stub

}

}