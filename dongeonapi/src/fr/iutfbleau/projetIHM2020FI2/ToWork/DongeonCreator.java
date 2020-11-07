package fr.iutfbleau.projetIHM2020FI2.ToWork;

import fr.iutfbleau.projetIHM2020FI2.API.*;
import fr.iutfbleau.projetIHM2020FI2.MNP.*;

import java.util.regex.*;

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
    private MainFrame frame;
    private int sorties, cartes;
        
    public DongeonCreator() {
        PassagePieceFactory usinePassagePiece = new PassagePieceFactoryNP();
        this.sorties = 0;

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

    /** La fonction getCurrentPiece renvoie la piece dans lequelle le joueur est présent
     * 
     * 
     * */
    public Piece getCurrentPiece()
    {
        return this.j.getPiece();
    }

    /** La fonction setMainFrame met la JFrame désiré comme la JFrame qu'on utilise
     * 
     * */
    public void setMainFrame(MainFrame f) {
        this.frame = f;

    }

    /** La fonction getFrame renvoie la JFrame qu'on utilise
     * 
     * */
    public MainFrame getFrame() {
        return this.frame;
    }


    public void updateView() {
        String analyse = this.getCurrentPiece().getDescription();
        getInfosSorties(analyse);
        Pattern nord = Pattern.compile("NORD");
        Pattern sud = Pattern.compile("SUD");
        Pattern ouest = Pattern.compile("OUEST");
        Pattern est = Pattern.compile("l\\'EST");
        

        Matcher matchnord = nord.matcher(analyse);
        Matcher matchsud = sud.matcher(analyse);
        Matcher matchouest = ouest.matcher(analyse);
        Matcher matchest = est.matcher(analyse);

        boolean trouvenord = matchnord.find();
        boolean trouvesud = matchsud.find();
        boolean trouveouest = matchouest.find();
        boolean trouveest = matchest.find();


        if (this.sorties == 1) {
            if (trouvenord) this.frame.setCartes(0);
            else if (trouvesud) this.frame.setCartes(7);
            else if (trouveouest) this.frame.setCartes(2);
            else if (trouveest) this.frame.setCartes(1);

        }
        else if (this.sorties == 2) {
            if (trouvenord) {
                if (trouveouest) {
                    if (trouveest) {
                        this.frame.setCartes(6);
                    }
                    else 
                    {
                        this.frame.setCartes(4);
                    }

                } else  {
                    if (trouveouest) {
                        this.frame.setCartes(6);
                    }
                    else  {
                        this.frame.setCartes(3);
                    }
             }
            }
            else {
                if (!trouvesud) {
                    if (trouveouest) {
                        if (trouveest) {
                            this.frame.setCartes(5);
                        }
                        else {
                            this.frame.setCartes(2);
                        }
                    }
                    else {
                        if (trouveest) this.frame.setCartes(1);
                        else  this.frame.setCartes(7);
                    }
                }
                else {
                    if (trouveouest) {
                        if (trouveest) {
                            this.frame.setCartes(10);
                        }
                        else {
                            this.frame.setCartes(9);
                        }
                    }
                    else {
                        if (trouveest) this.frame.setCartes(8);
                        else  this.frame.setCartes(7);
                    }
                    
                }
            } 

    
           
    }
    else  {
       if (!trouvesud) this.frame.setCartes(6);
       else this.frame.setCartes(10);
    }

}
    
 

    public void setPiece(Passage p){
        this.j.setPiece(p.getAutrePiece(j.getPiece()));
        updateView();
    }



    public void getInfosSorties(String info) {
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
                if (trouvevide) this.sorties = 0;
                else if (trouveun) this.sorties = 1;
                else if (trouveplusieurs)  {
                    //On récupète la valeur numérique de sorties et on la stocke dans un int
                    String plusieursfind = matchPlusieurs.group(0);
                    Pattern nombreSorties = Pattern.compile("\\d+");
                    Matcher matchsorties = nombreSorties.matcher(plusieursfind);
                    boolean trouvesorties = matchsorties.find();
                    if (trouvesorties) this.sorties =  Integer.parseInt(matchsorties.group(0));		
            }
        }
}
