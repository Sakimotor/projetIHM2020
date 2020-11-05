package fr.iutfbleau.projetIHM2020FI2.ToWork;

import  java.awt.event.*;
import java.util.regex.*;

import fr.iutfbleau.projetIHM2020FI2.API.*;
import fr.iutfbleau.projetIHM2020FI2.MNP.*;

public class ButtonListener implements ActionListener {
	private DongeonCreator dongeon;

	public ButtonListener(DongeonCreator d)
	{
		this.dongeon = d;
	}

	public void actionPerformed(ActionEvent e) {
		String nom = e.getActionCommand();
		Passage p = dongeon.getCurrentPiece().getPassage(Direction.NORD);
		String info = dongeon.getCurrentPiece().getDescription();
		int sorties = getInfos(info);
		switch(nom){
			case "up":
			p = dongeon.getCurrentPiece().getPassage(Direction.NORD);
			if( p != null)
			{
				this.dongeon.getFrame().logJeu("Le joueur ouvre la porte au nord.");

				this.dongeon.setPiece(p);
			}
			else this.dongeon.getFrame().logJeu("Porte du nord verrouillée.");
			break;

			case "down": 
			 p = dongeon.getCurrentPiece().getPassage(Direction.SUD);
			if( p != null)
			{
				this.dongeon.getFrame().logJeu("Le joueur ouvre la porte au sud.");

				this.dongeon.setPiece(p);
			}
			else this.dongeon.getFrame().logJeu("Porte du sud verrouillée.");
			break;

			case "left": 
			 p = dongeon.getCurrentPiece().getPassage(Direction.OUEST);
			if( p != null)
			{
				this.dongeon.getFrame().logJeu("Le joueur ouvre la porte à l'ouest.");

				this.dongeon.setPiece(p);
			}
			else this.dongeon.getFrame().logJeu("Porte de l'ouest verrouillée.");
			break;

			case "right": 
			 p = dongeon.getCurrentPiece().getPassage(Direction.EST);
			if( p != null)
			{
				this.dongeon.getFrame().logJeu("Le joueur ouvre la porte à l'est.");

				this.dongeon.setPiece(p);
			}
			else this.dongeon.getFrame().logJeu("Porte de l'est verrouillée.");
			break;

			case "middle": 
			this.dongeon.getFrame().logJeu(info + "");
			break;
		}
	}



public int getInfos(String info) {
	int sorties = -1;
			//On prépare la requête regex
			Pattern vide = Pattern.compile("La pièce n'a pas de sortie\\.", Pattern.CANON_EQ);
			Pattern un = Pattern.compile("La pièce a une seule sortie\\.", Pattern.CANON_EQ);
			Pattern plusieurs = Pattern.compile("La pièce a \\d+ sorties\\.", Pattern.CANON_EQ);
			//On analyse la description de la salle via des requêtes regex
			Matcher matchVide = vide.matcher(info);
			Matcher matchUn = un.matcher(info); 
			Matcher matchPlusieurs = plusieurs.matcher(info);
			//On affecte les résultats à des booléens, sinon on ne peut pas exploiter de groupes
			boolean trouvevide = matchVide.find();
			boolean trouveun = matchUn.find();
			boolean trouveplusieurs = matchPlusieurs.find();
			//On interprète les résultats des requêtes regex
			if (trouvevide) sorties = 0;
			else if (trouveun) sorties = 1;
			else if (trouveplusieurs)  {
				//On récupète la valeur numérique de sorties et on la stocke dans un int
				String plusieursfind = matchPlusieurs.group(0);
				Pattern nombreSorties = Pattern.compile("\\d+");
				Matcher matchsorties = nombreSorties.matcher(plusieursfind);
				boolean trouvesorties = matchsorties.find();
				if (trouvesorties) sorties =  Integer.parseInt(matchsorties.group(0));		
		}
		return sorties;
	}


}