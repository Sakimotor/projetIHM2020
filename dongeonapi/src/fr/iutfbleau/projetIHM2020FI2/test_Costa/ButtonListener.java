package fr.iutfbleau.projetIHM2020FI2.test_Costa;


import  javax.swing.*;
import  java.awt.*;
import  java.awt.event.*;

public class ButtonListener implements ActionListener {


	public void actionPerformed(ActionEvent e) {
		String nom = e.getActionCommand();
		if (nom.equals("up")) System.out.println("up");
			else if (nom.equals("down")) System.out.println("down");
			else if (nom.equals("left")) {System.out.println("left");
			//cartes.previous(test2);
			}
			else if (nom.equals("right")) {
				System.out.println("right");
			////cartes.next(test2);
			}
			else if (nom.equals("middle")) System.out.println("middle");
		}
	}


