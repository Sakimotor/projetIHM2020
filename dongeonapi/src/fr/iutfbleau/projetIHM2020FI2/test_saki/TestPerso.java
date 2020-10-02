package fr.iutfbleau.projetIHM2020FI2.test_saki;
import fr.iutfbleau.projetIHM2020FI2.API.*;
import fr.iutfbleau.projetIHM2020FI2.MNP.*;

public class TestPerso{

	public static void main(String[] args) {
		// Une usinePassagePiece à produire les pièces et passage du dongeon (sert de constructeur et de mémoire pour les pièces et passage).
		PassagePieceFactory usinePassagePiece = new PassagePieceFactoryNP();


		//    Illustration de l'exemple de dongeon 
		//
		//    [NB. les passages pourraient être des couloir arbitraires, pouvant se croiser.]              
		//
		//          p4    -   p5     
		//          |         |      
		//    	    p2 - p3 - p6 - p7
		//    	    |              |
		//    p11 - p1 - p0 - p9 - p8 - p10
		//

		Piece p0 = usinePassagePiece.newPiece();
		Piece p1 = usinePassagePiece.newPiece();
		Piece p2 = usinePassagePiece.newPiece();
		Piece p3 = usinePassagePiece.newPiece();
		Piece p4 = usinePassagePiece.newPiece();
		Piece p5 = usinePassagePiece.newPiece();
		Piece p6 = usinePassagePiece.newPiece();
		Piece p7 = usinePassagePiece.newPiece();
		Piece p8 = usinePassagePiece.newPiece();	
		Piece p9 = usinePassagePiece.newPiece();
		Piece p10 = usinePassagePiece.newPiece();
		Piece p11 = usinePassagePiece.newPiece();


		Passage p0p1 = usinePassagePiece.newPassage(Direction.OUEST,p0,Direction.EST,p1);
		Passage p0p9 = usinePassagePiece.newPassage(Direction.EST,p0,Direction.OUEST,p9);
		Passage p1p11 = usinePassagePiece.newPassage(Direction.OUEST,p1,Direction.EST,p11);
		Passage p2p1 = usinePassagePiece.newPassage(Direction.SUD,p2,Direction.NORD,p1);
		Passage p2p3 = usinePassagePiece.newPassage(Direction.EST,p2,Direction.OUEST,p3);
		Passage p2p4 = usinePassagePiece.newPassage(Direction.NORD,p2,Direction.SUD,p4);
		Passage p5p4 = usinePassagePiece.newPassage(Direction.OUEST,p5,Direction.EST,p4);
		Passage p5p6 = usinePassagePiece.newPassage(Direction.SUD,p5,Direction.NORD,p6);
		Passage p6p3 = usinePassagePiece.newPassage(Direction.OUEST,p6,Direction.EST,p3);
		Passage p7p6 = usinePassagePiece.newPassage(Direction.OUEST,p7,Direction.EST,p6);
		Passage p7p8 = usinePassagePiece.newPassage(Direction.SUD,p7,Direction.NORD,p8);
		Passage p8p9 = usinePassagePiece.newPassage(Direction.OUEST,p8,Direction.EST,p9);
		Passage p8p10 = usinePassagePiece.newPassage(Direction.EST,p8,Direction.OUEST,p10);

		System.out.print("Création du dongeon.\n");
		
		Joueur j = new JoueurNP();
		j.setPiece(p0);
		System.out.print("Création du joueur.\n");


		//Une usineTruc pour produire des trucs.
		TrucFactory usineTruc = new TrucFactoryNP();
		Truc t0 = usineTruc.newTruc(TypeTruc.ALCOOL,"une bouteille de rhum hors d'âge");
		Truc t1 = usineTruc.newTruc(TypeTruc.CLE,"une clé en bronze");
		Truc t2 = usineTruc.newTruc(TypeTruc.EAU,"une cruche d'eau");
		Truc t3 = usineTruc.newTruc(TypeTruc.EAU,"une gourde d'eau");
		Truc t4 = usineTruc.newTruc(TypeTruc.GOODIES,"une bourse en cuir avec 10 euros");	
		Truc t5 = usineTruc.newTruc(TypeTruc.GOODIES,"une bourse en cuir avec 150 euros");
		Truc t6 = usineTruc.newTruc(TypeTruc.ALCOOL,"du bon vieux saké");
		Truc t7 = usineTruc.newTruc(TypeTruc.CLE,"Dad's Key");
		Truc t8 = usineTruc.newTruc(TypeTruc.EAU,"de la Cristalline");
		System.out.print("Création des objets.\n");

		if (p0.addTruc(t0)&&p0.addTruc(t1)&&p1.addTruc(t2)&&p1.addTruc(t3)&&p11.addTruc(t4)&&p2.addTruc(t5)&&p2.addTruc(t6)&&p3.addTruc(t7)&&p3.addTruc(t8))
			System.out.print("Ajout des objets dans les pièces du dongeon.\n");

		System.out.println("==========================");
		//description pièce du joueur et son sac à dos.
		System.out.print(j.getPiece().getDescription());
		System.out.println("\n==========================");
		// action sur une porte
		Passage p = j.getPiece().getPassage(Direction.OUEST);
		//de p0 à p1
		if (p.agir(null)) {//"le joueur" agit sur le passage à l'ouest, en cas de changement la méthode retourne vrai.
			System.out.print("Le joueur ouvre la porte à l'ouest.\n");	
			j.setPiece(p.getAutrePiece(j.getPiece())); 
			System.out.print(j.getPiece().getDescription());
		System.out.println("\n==========================");
		}
		//de p1 à p11
		p = j.getPiece().getPassage(Direction.OUEST);
		if (p.agir(null)) {//"le joueur" agit sur le passage à l'ouest, en cas de changement la méthode retourne vrai.
			System.out.print("Le joueur ouvre la porte à l'ouest.\n");	
			j.setPiece(p.getAutrePiece(j.getPiece())); 
			System.out.print(j.getPiece().getDescription());
		System.out.print(j.getDescription());
		System.out.println("==========================");
		}
		//de p11 à p1
		p = j.getPiece().getPassage(Direction.EST);
		if (p.agir(null)) {//"le joueur" agit sur le passage à l'est, en cas de changement la méthode retourne vrai.
			System.out.print("Le joueur ouvre la porte à l'est.\n");	
			j.setPiece(p.getAutrePiece(j.getPiece())); 
			System.out.print(j.getPiece().getDescription());
		System.out.print(j.getDescription());
		System.out.println("==========================");
		}
		//de p1 à p2
		p = j.getPiece().getPassage(Direction.NORD);
		if (p.agir(null)) {//"le joueur" agit sur le passage à l'est, en cas de changement la méthode retourne vrai.
			System.out.print("Le joueur ouvre la porte à l'nord.\n");	
			j.setPiece(p.getAutrePiece(j.getPiece())); 
			System.out.print(j.getPiece().getDescription());
		System.out.print(j.getDescription());
		System.out.println("==========================");
		}
		//de p2 à p3
		p = j.getPiece().getPassage(Direction.EST);
		if (p.agir(null)) {//"le joueur" agit sur le passage à l'est, en cas de changement la méthode retourne vrai.
			System.out.print("Le joueur ouvre la porte à l'nord.\n");	
			j.setPiece(p.getAutrePiece(j.getPiece())); 
			System.out.print(j.getPiece().getDescription());
		System.out.print(j.getDescription());
		System.out.println("==========================");
		}





	}
}