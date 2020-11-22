package fr.iutfbleau.projetIHM2020FI2.ToWork;

import java.awt.event.*;
import java.util.*;
import javax.swing.*;
import javax.swing.event.MouseInputListener;

import fr.iutfbleau.projetIHM2020FI2.API.*;
import fr.iutfbleau.projetIHM2020FI2.MP.*;

/*
* Classe qui gère l'interaction du joueur avec le menu de sauvegarde/chargement
*/
public class SaveListener implements MouseInputListener {
    private DongeonCreator dongeon;
    private SaveGame save;
    private JDialog frame;
	public SaveListener(DongeonCreator d,JDialog j) {
        this.dongeon = d;
        this.frame = j;
    }

	/**
	 * @param e
	 */
	public void mouseClicked(MouseEvent e) {
        String nom = ((JLabel) e.getSource()).getName();
        switch (nom) {
            case "Sauvegarde n°1":
            System.out.println("1");
            this.save = new SaveGame(dongeon, 1);
            this.frame.dispose();
            break;
            case "Sauvegarde n°2":
            System.out.println("1");
            this.save = new SaveGame(dongeon, 2);
            this.frame.dispose();
            break;
            case "Sauvegarde n°3":
            System.out.println("1");
            this.save = new SaveGame(dongeon, 3);
            this.frame.dispose();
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

    @Override
    public void mouseDragged(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    @Override
    public void mouseMoved(MouseEvent e) {
        // TODO Auto-generated method stub

    }

}