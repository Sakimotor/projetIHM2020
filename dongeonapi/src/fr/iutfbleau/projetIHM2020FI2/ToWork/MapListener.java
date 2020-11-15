package fr.iutfbleau.projetIHM2020FI2.ToWork;

import java.awt.event.*;
/*
* Classe qui gère l'interaction du joueur avec les boutons de défilement de la Minimap
*/
public class MapListener implements MouseListener {
	private MapFrame map;
	public MapListener(MapFrame m){
		this.map = m;
	}

    
	/** 
	 * Méthode qui déplace la minimap selon l'endroit où la souris a été appuyée
	 * @param e
	 */
	@Override
	public void mouseClicked (MouseEvent e) {
		int posX = e.getX();
		int posY = e.getY();
		
		if (posX < map.getWidth()/8){
			map.goLeft();
		}
		else if (posX > map.getWidth()/8*7) {
			map.goRight();
		}
		if (posY < map.getHeight()/8){
			map.goUp();
		}
		else if (posY > map.getHeight()/8*7) {
			map.goDown();
		}
	}
	/**
	 * * Méthode utile si l'on veut agir sur un <b> survol de souris </b> (par-dessus une case par exemple).
	 */
	@Override
	public void mouseEntered(MouseEvent evenement){


	}
	/**
	 * Méthode utile si l'on veut agir sur une <b> fin de survol  </b> survol de souris.
	 */        // debut du survol
	@Override
	public void mouseExited(MouseEvent evenement){

	}
	/**
	 * Méthode utile si l'on veut agir sur un <b> maintien de touche </b>.
	 */         // fin du survol
	@Override
	public void mousePressed(MouseEvent evenement){

	}
	/**
	 * Méthode utile si l'on veut agir sur un <b>lâcher de touche </b>.

	 */         // un bouton appuyé
	@Override
	public void mouseReleased(MouseEvent evenement) {;
	}        // un bouton relâché


    
}
