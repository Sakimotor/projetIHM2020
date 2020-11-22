package fr.iutfbleau.projetIHM2020FI2.ToWork;

import java.awt.event.*;
import java.util.Iterator;
import java.awt.*;

import javax.swing.*;

import fr.iutfbleau.projetIHM2020FI2.API.*;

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
     * 
     * @param e
     */
    @Override
    public void mouseClicked(MouseEvent e) {
        for (int i = 0; i < 4; i++) {
            if (((JLabel) e.getSource()).getName().equals("obj" + i)) {
                ouvrirInventaire(i);
            }

        }

    }

    public void ouvrirInventaire(int i) {
        JDialog listeobjets = new JDialog();
        JLabel descfenetre = new JLabel("Liste d'objets de type ALCOOL");
        descfenetre.setHorizontalAlignment(JLabel.CENTER);
        descfenetre.setFont(new Font("Verdana", Font.BOLD, 34));
        Joueur j = this.invent.getJoueur();
        Iterator<Truc> listetrucs = j.getTrucs();
        JPanel listing = new JPanel();
        listeobjets.add(descfenetre, BorderLayout.NORTH);
        listing.setLayout(new GridLayout(3, 3));
        switch (i) {
            case 0:
                while (listetrucs.hasNext()) {
                    Truc t = listetrucs.next();
                    if (t.getTypeTruc() == TypeTruc.ALCOOL) {
                        JLabel label = new JLabel(t.getDescription());
                        label.setName(t.getDescription());
                        label.setBorder(BorderFactory.createEtchedBorder());
                        label.setFont(new Font("Arial", Font.BOLD, 27));
                        label.setHorizontalAlignment(JLabel.CENTER);
                        label.addMouseListener(new ItemListener(this.invent, listeobjets));
                        listing.add(label);
                    }
                }
                break;
            case 1:
                descfenetre.setText("Liste d'objets de type GOODIES");
                while (listetrucs.hasNext()) {
                    Truc t = listetrucs.next();
                    if (t.getTypeTruc() == TypeTruc.GOODIES) {
                        JLabel label = new JLabel(t.getDescription());
                        label.setName(t.getDescription());
                        label.setBorder(BorderFactory.createEtchedBorder());
                        label.setFont(new Font("Arial", Font.BOLD, 27));
                        label.setHorizontalAlignment(JLabel.CENTER);
                        listing.add(label);
                    }
                }
                break;
            case 2:
                descfenetre.setText("Liste d'objets de type CLE");
                while (listetrucs.hasNext()) {
                    Truc t = listetrucs.next();
                    if (t.getTypeTruc() == TypeTruc.CLE) {
                        JLabel label = new JLabel(t.getDescription());
                        label.setName(t.getDescription());
                        label.setBorder(BorderFactory.createEtchedBorder());
                        label.setFont(new Font("Arial", Font.BOLD, 27));
                        label.setHorizontalAlignment(JLabel.CENTER);
                        listing.add(label);
                    }
                }
                break;
            case 3:
                descfenetre.setText("Liste d'objets de type EAU");
                while (listetrucs.hasNext()) {
                    Truc t = listetrucs.next();
                    if (t.getTypeTruc() == TypeTruc.EAU) {
                        JLabel label = new JLabel(t.getDescription());
                        label.setName(t.getDescription());
                        label.setBorder(BorderFactory.createEtchedBorder());
                        label.setFont(new Font("Arial", Font.BOLD, 27));
                        label.setHorizontalAlignment(JLabel.CENTER);
                        label.addMouseListener(new ItemListener(this.invent, listeobjets));
                        listing.add(label);
                    }
                }
                break;
        }
        listeobjets.add(listing);
        listeobjets.setLocation(200, 300);
        listeobjets.setSize(1000, 300);
        listeobjets.setResizable(false);
        listeobjets.setVisible(true);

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