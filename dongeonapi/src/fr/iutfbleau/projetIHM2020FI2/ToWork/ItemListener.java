package fr.iutfbleau.projetIHM2020FI2.ToWork;

import java.awt.event.*;
import javax.swing.*;

import fr.iutfbleau.projetIHM2020FI2.API.*;

/*
* Classe qui s'occupe des interactions du joueur avec le panneau de l'inventaire
*/
public class ItemListener implements MouseListener {
    private Inventory invent;
    private JDialog dialog;

    public ItemListener(Inventory inventory, JDialog d) {
        this.invent = inventory;
        this.dialog = d;
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        String obj = ((JLabel) e.getSource()).getName();
        if (JOptionPane.showConfirmDialog(this.invent.getFrame(), "Voulez-vous utiliser " + obj + "?", "Utiliser objet ?", JOptionPane.OK_CANCEL_OPTION) != JOptionPane.OK_OPTION) {
            if (JOptionPane.showConfirmDialog(this.invent.getFrame(), "Voulez-vous jeter " + obj + "?", "Jeter objet ?", JOptionPane.OK_CANCEL_OPTION) == JOptionPane.OK_OPTION) {
                this.invent.jeterObjet(obj);
            }
        }
        else this.invent.utiliserObjet(obj);
        dialog.dispose();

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