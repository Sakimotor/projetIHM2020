package fr.iutfbleau.projetIHM2020FI2.ToWork;


import java.awt.event.*;
import javax.swing.*;

public class InventoryListener implements MouseListener {

    @Override
    public void mouseClicked(MouseEvent e) {
       for (int i = 0; i < 10; i++) {
           if (((JLabel) e.getSource()).getName().equals("obj"+i)){
               System.out.println("obj"+i);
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

}