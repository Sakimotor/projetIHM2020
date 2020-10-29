package fr.iutfbleau.projetIHM2020FI2.test_Costa;

import fr.iutfbleau.projetIHM2020FI2.API.*;
import fr.iutfbleau.projetIHM2020FI2.MNP.*;

public class DongeonCreator {
    private Piece p0;
    private Piece p1;
    private Piece p2;
    private Piece p3;
    private Piece p4;
    private Piece p5;
    private Piece p6;
    private Piece p7;
    private Piece p8;	
    private Piece p9;

    private Passage p0p1;
    private Passage p0p2;
    private Passage p0p3;
    private Passage p1p5;
    private Passage p2p4;
    private Passage p3p4;
    private Passage p3p9;
    private Passage p5p6;
    private Passage p6p7;
    private Passage p7p8;
    private Passage p8p9;
    
    private Joueur j;
        
    public DongeonCreator() {
        PassagePieceFactory usinePassagePiece = new PassagePieceFactoryNP();

        //    Illustration de l'exemple de dongeon 
		//
		//    [NB. les passages pourraient être des couloir arbitraires, pouvant se croiser.]              
		//
		//          p2 - p4     
		//          |    |      .
		//     p1 - p0 - p3 - p9
        //     |              |
        //     p5 - p6 - p7 - p8
        
        //Creation des pieces et leurs passages:

		this.p0 = usinePassagePiece.newPiece();
		this.p1 = usinePassagePiece.newPiece();
		this.p2 = usinePassagePiece.newPiece();
		this.p3 = usinePassagePiece.newPiece();
		this.p4 = usinePassagePiece.newPiece();
		this.p5 = usinePassagePiece.newPiece();
		this.p6 = usinePassagePiece.newPiece();
		this.p7 = usinePassagePiece.newPiece();
		this.p8 = usinePassagePiece.newPiece();	
		this.p9 = usinePassagePiece.newPiece();

        //portes de la salle p0
        this.p0p1 = usinePassagePiece.newPassage(Direction.OUEST,p0,Direction.EST,p1);
		this.p0p2 = usinePassagePiece.newPassage(Direction.NORD,p0,Direction.SUD,p2);
        this.p0p3 = usinePassagePiece.newPassage(Direction.EST,p0,Direction.OUEST,p3);
        
        //Portes de la salle p1
		//p1p0 = p0p1
        this.p1p5 = usinePassagePiece.newPassage(Direction.SUD,p1,Direction.NORD,p5);
        
        //Portes de la salle p2
        //p2p0 = p0p2
        this.p2p4 = usinePassagePiece.newPassage(Direction.EST,p2,Direction.OUEST,p4);

        //Portes de la salle p3
        //p3p0 = p0p3
        this.p3p4 = usinePassagePiece.newPassage(Direction.NORD,p3,Direction.SUD,p4);
        this.p3p9 = usinePassagePiece.newPassage(Direction.EST,p3,Direction.OUEST,p9);

        //Portes de la salle p4
        //p4p2 = p2p4
        //p4p3 = p3p4

        //Portes de la salle p5
        //p5p1 = p1p5
        this.p5p6 = usinePassagePiece.newPassage(Direction.EST,p5,Direction.OUEST,p6);

        //Portes de la salle p6
        //p6p5 = p5p6
        this.p6p7 = usinePassagePiece.newPassage(Direction.EST,p6,Direction.OUEST,p7);

        //Portes de la salle p7
        //p7p6 = p6p7
        this.p7p8 = usinePassagePiece.newPassage(Direction.EST,p7,Direction.OUEST,p8);

        //Portes de la salle p8
        //p8p7 = p7p8
        this.p8p9 = usinePassagePiece.newPassage(Direction.NORD,p8,Direction.SUD,p9);

        //Portes de la salle p9
        //p9p3 = p3p9
        //p9p8 = p8p9
        System.out.print("Création du dongeon.\n");

        //Creation de jouer: 
        this.j = new JoueurNP();
		this.j.setPiece(p0);     //on met le jouer en piece p0
        System.out.print("Création du joueur.\n");
    }

    public Piece getCurrentPiece()
    {
        return this.j.getPiece();
    }
}
