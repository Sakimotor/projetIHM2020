package fr.iutfbleau.projetIHM2020FI2.ToWork;

import java.awt.event.*;
import javax.swing.*;

/*
* Classe qui s'occupe des interactions du joueur avec le panneau de l'inventaire
*/
public class InventoryListener implements MouseListener {
    private Inventory invent;
    public InventoryListener(Inventory inventory) {
        this.invent = inventory;
    }

    
    /** 
     * Méthode qui exécute l'utilisation d'un objet demandé par le joueur
     * @param e
     */
    @Override
    public void mouseClicked(MouseEvent e) {
       for (int i = 0; i < 4; i++) {
           if (((JLabel) e.getSource()).getName().equals("obj"+i)){
            this.invent.utiliserObjet(i);
           }

       }

    }

    

    
    /** 
     * @param e
     */
    @Override
    public void mousePressed(MouseEvent e) {
        // TODO Auto-generated method stub

    }


    
    /** 
     * @param e
     */
    @Override
    public void mouseReleased(MouseEvent e) {
        // TODO Auto-generated method stub

    }


    
    /** 
     * @param e
     */
    @Override
    public void mouseEntered(MouseEvent e) {
        // TODO Auto-generated method stub

    }

    

    
    /** 
     * @param e
     */
    @Override
    public void mouseExited(MouseEvent e) {
        // TODO Auto-generated method stub

    }

}