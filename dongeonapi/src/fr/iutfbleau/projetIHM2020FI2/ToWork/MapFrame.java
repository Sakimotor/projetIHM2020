package fr.iutfbleau.projetIHM2020FI2.ToWork;

import fr.iutfbleau.projetIHM2020FI2.API.*;

import javax.swing.*;
import java.awt.*;
import java.util.*;

/*
* Classe qui s'occupe du dessin de la minimap
*/
public class MapFrame extends JComponent {
    
    /**
     *
     */
    private static final long serialVersionUID = 1L;
    private Iterator<Piece> listepieces;
    private int posX, posY, longueur, hauteur, departX, departY, decalgauche, decalhaut;
    private String[] listesalles, etatpassages;

    public MapFrame(Iterator<Piece> p){
        this.listepieces = p;
        this.listesalles = this.etatpassages = new String[1];
        this.decalgauche = 0;
        this.decalhaut = 0;

    }

    
    /** 
     * Dessin.
     * @param pinceau
     */
    @Override
	protected void paintComponent( Graphics pinceau) {
        //On désigne des variables relatives à la taille de l'écran
		Dimension d = this.getSize();
		double width;
		double height;
		if (d.getWidth() >= d.getHeight()) {
			width =  d.getWidth();
			height = d.getHeight();
		}
		else {
			width =  d.getHeight();
			height = d.getWidth();

        }
        hauteur = 50;
        longueur =  hauteur;
        posX = departX = (int)width/2 - hauteur;
        posY = departY = (int)height/2 - longueur;
        //On crée le pinceau
		Graphics secondPinceau = pinceau.create();
		if (this.isOpaque()) {
			secondPinceau.setColor(this.getBackground());
			secondPinceau.fillRect(0, 0, (int)d.getWidth(), (int)d.getHeight());
        }
        secondPinceau.setColor(Color.BLACK);
        Font police = getFont();
		police = police.deriveFont(Font.BOLD, 24);
		secondPinceau.setFont(police);
        //On dessine le point de départ
        secondPinceau.drawRect(departX + this.decalgauche, departY + this.decalhaut, longueur , hauteur);
        //On dessine les flèches qui permettent de défiler à gauche et à droite de la minimap
        for (int i = 0; i < 5; i++) {
        secondPinceau.drawLine(20+i, (int)height/2, (int)width/20+i, (int)height/2-40);
        secondPinceau.drawLine(20+i, (int)height/2, (int)width/20+i,(int)height/2+40);
        }
        for (int i = 0; i < 5; i++) {
            secondPinceau.drawLine((int)width-((int)width/20+i), (int)height/2-40,(int)width - 20 - i,(int)height/2);
            secondPinceau.drawLine((int)width-((int)width/20+i), (int)height/2+40,(int)width - 20- i,(int)height/2);
        }
        for (int i = 0; i < 5; i++) {
            secondPinceau.drawLine((int)width/2, 20+i, (int)width/2-40, (int)height/10+i);
            secondPinceau.drawLine((int)width/2, 20+i, (int)width/2+40, (int)height/10+i);
        }
            for (int i = 0; i < 5; i++) {
                secondPinceau.drawLine((int)width/2-40, (int)height-((int)height/10+i), (int)width/2, (int)height - 20- i);
                secondPinceau.drawLine((int)width/2+40, (int)height-((int)height/10+i), (int)width/2, (int)height - 20- i);
        }
        //On dessine le reste de la Minimap
        for (int i = 0; i < this.listesalles.length; i++) {
            if (this.listesalles[i] != null) {
           String compare = this.listesalles[i].replace("\n", "").replace("\r", "");
           String etat = this.etatpassages[i].replace("\n", "").replace("\r", "");
            if (compare.equals("N"))  {
                int passageX = posX + longueur/3;
                posY = posY - hauteur/2;
                secondPinceau.drawRect(passageX + this.decalgauche, posY + this.decalhaut, longueur/3, hauteur/2);
                if (etat.equals("O")) secondPinceau.fillRect(passageX + this.decalgauche, posY + this.decalhaut, longueur/3, hauteur/2);
                posY = posY - hauteur;
                secondPinceau.drawRect(posX + this.decalgauche, posY + this.decalhaut, longueur , hauteur);
            }
            else if (compare.equals("S"))  {
                int passageX = posX + longueur/3;
                posY = posY + hauteur;
                secondPinceau.drawRect(passageX + this.decalgauche, posY + this.decalhaut, longueur/3, hauteur/2);
                if (etat.equals("O")) secondPinceau.fillRect(passageX + this.decalgauche, posY + this.decalhaut, longueur/3, hauteur/2);
                posY = posY + hauteur/2;
                secondPinceau.drawRect(posX + this.decalgauche, posY + this.decalhaut, longueur , hauteur);
            }
            else if (compare.equals("E"))  {
                posX = posX + longueur;
                int passageY = posY + hauteur/3;
                secondPinceau.drawRect(posX + this.decalgauche, passageY + this.decalhaut, longueur/2, hauteur/3);
                if (etat.equals("O")) secondPinceau.fillRect(posX + this.decalgauche, passageY + this.decalhaut, longueur/2, hauteur/3);
                posX = posX + longueur/2;
                secondPinceau.drawRect(posX + this.decalgauche, posY + this.decalhaut, longueur , hauteur);
            }
            else if (compare.equals("O"))  {
                posX = posX - longueur/2;
                int passageY = posY + hauteur/3;
                secondPinceau.drawRect(posX + this.decalgauche, passageY + this.decalhaut, longueur/2, hauteur/3);
                if (etat.equals("O")) secondPinceau.fillRect(posX + this.decalgauche, passageY + this.decalhaut, longueur/2, hauteur/3);
                posX = posX - longueur;
                secondPinceau.drawRect(posX + this.decalgauche, posY + this.decalhaut, longueur , hauteur);
            }
    }
}
    //On colorie les cases du point de départ et la position du joueur
    secondPinceau.setColor(Color.RED);
    secondPinceau.fillRect(posX + this.decalgauche, posY + this.decalhaut, longueur , hauteur);
    secondPinceau.setColor(Color.GREEN);
    secondPinceau.fillRect(departX + this.decalgauche, departY + this.decalhaut, longueur , hauteur);
    secondPinceau.setColor(Color.BLACK);
    secondPinceau.drawString("D", departX - secondPinceau.getFontMetrics().stringWidth("D")*1/8 + this.decalgauche, departY + secondPinceau.getFontMetrics().getHeight() + this.decalhaut);
    secondPinceau.drawString("J", posX+ secondPinceau.getFontMetrics().stringWidth("J")*3 + this.decalgauche, posY + secondPinceau.getFontMetrics().getHeight() + this.decalhaut);

    MapListener listen = new MapListener(this);
    this.addMouseListener(listen);
}


/** 
 * On met à jour la minimap selon le trajet parcouru par le joueur 
 * @param pp
 * @param paz
 */
public void updateMap(Iterator<Piece> pp, Passage paz) {
    //On initialise deux StringBuilders, un pour les salles parcourues, un autre pour les passages empruntés par le joueur
    this.listepieces = pp;
    StringBuilder sb = new StringBuilder("");
    StringBuilder bb = new StringBuilder("");
    Piece p = this.listepieces.next();
    Piece p2 = p;
    Iterator<Piece> dernieres = paz.getPieces();
    //On analyse le parcours du joueur
    while (this.listepieces.hasNext()){
       
        p2 = this.listepieces.next();
            if (p.getPassage(Direction.NORD) != null && p.getPassage(Direction.NORD).getAutrePiece(p) == p2) {
                sb.append("N\n");
                if (p.getPassage(Direction.NORD).getEtatPassage() != EtatPassage.CLOSED) {
                    bb.append("O\n");
                } else bb.append("F\n");
            }
             if (p.getPassage(Direction.SUD) != null && p.getPassage(Direction.SUD).getAutrePiece(p) == p2) {
                sb.append("S\n");
                if (p.getPassage(Direction.SUD).getEtatPassage() != EtatPassage.CLOSED) {
                    bb.append("O\n");
                } else bb.append("F\n");
            }
             if (p.getPassage(Direction.OUEST) != null && p.getPassage(Direction.OUEST).getAutrePiece(p) == p2) {
                sb.append("O\n");
                if (p.getPassage(Direction.OUEST).getEtatPassage() != EtatPassage.CLOSED) {
                    bb.append("O\n");
                } else bb.append("F\n");
            }
             if (p.getPassage(Direction.EST) != null && p.getPassage(Direction.EST).getAutrePiece(p) == p2) {
                sb.append("E\n");
                if (p.getPassage(Direction.EST).getEtatPassage() != EtatPassage.CLOSED) {
                    bb.append("O\n");
                } else bb.append("F\n");
            }
            p = p2;
           
    }
    //Parfois la boucle n'allait pas jusqu'au bout donc je l'ai réitérée et ça semble fonctionner
    while (dernieres.hasNext()){
       
        p2 = dernieres.next();
        if (p.getPassage(Direction.NORD) != null && p.getPassage(Direction.NORD).getAutrePiece(p) == p2) {
            sb.append("N\n");
            if (p.getPassage(Direction.NORD).getEtatPassage() != EtatPassage.CLOSED) {
                bb.append("O\n");
            } else bb.append("F\n");
        }
         if (p.getPassage(Direction.SUD) != null && p.getPassage(Direction.SUD).getAutrePiece(p) == p2) {
            sb.append("S\n");
            if (p.getPassage(Direction.SUD).getEtatPassage() != EtatPassage.CLOSED) {
                bb.append("O\n");
            } else bb.append("F\n");
        }
         if (p.getPassage(Direction.OUEST) != null && p.getPassage(Direction.OUEST).getAutrePiece(p) == p2) {
            sb.append("O\n");
            if (p.getPassage(Direction.OUEST).getEtatPassage() != EtatPassage.CLOSED) {
                bb.append("O\n");
            } else bb.append("F\n");
        }
         if (p.getPassage(Direction.EST) != null && p.getPassage(Direction.EST).getAutrePiece(p) == p2) {
            sb.append("E\n");
            if (p.getPassage(Direction.EST).getEtatPassage() != EtatPassage.CLOSED) {
                bb.append("O\n");
            } else bb.append("F\n");
        }
           
    }
    
    this.listesalles = sb.toString().split("\n");
    this.etatpassages = bb.toString().split("\n");
    repaint();                  
}
/*
* Décalage de la carte à gauche
*/
public void goLeft() {
    this.decalgauche += 5;
    repaint();
}

/*
* Décalage de la carte à droite
*/
public void goRight() {
    this.decalgauche -= 5;
    repaint();
}
/*
* Décalage de la carte en haut
*/
public void goUp() {
    this.decalhaut += 5;
    repaint();
}

/*
* Décalage de la carte en bas
*/
public void goDown() {
    this.decalhaut -= 5;
    repaint();
}

}