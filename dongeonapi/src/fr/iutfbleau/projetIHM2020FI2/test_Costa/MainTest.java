package fr.iutfbleau.projetIHM2020FI2.test_Costa;

import javax.swing.*;
import java.awt.*;
import java.io.File;

import fr.iutfbleau.projetIHM2020FI2.API.*;
import fr.iutfbleau.projetIHM2020FI2.MNP.*;

public class MainTest{
    public static void main(String[] args) {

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

        //portes de la salle p0
        Passage p0p1 = usinePassagePiece.newPassage(Direction.OUEST,p0,Direction.EST,p1);
		Passage p0p2 = usinePassagePiece.newPassage(Direction.NORD,p0,Direction.SUD,p2);
        Passage p0p3 = usinePassagePiece.newPassage(Direction.EST,p0,Direction.OUEST,p3);
        
        //Portes de la salle p1
		//p1p0 = p0p1
        Passage p1p5 = usinePassagePiece.newPassage(Direction.SUD,p1,Direction.NORD,p5);
        
        //Portes de la salle p2
        //p2p0 = p0p2
        Passage p2p4 = usinePassagePiece.newPassage(Direction.EST,p2,Direction.OUEST,p4);

        //Portes de la salle p3
        //p3p0 = p0p3
        Passage p3p4 = usinePassagePiece.newPassage(Direction.NORD,p3,Direction.SUD,p4);
        Passage p3p9 = usinePassagePiece.newPassage(Direction.EST,p3,Direction.OUEST,p9);

        //Portes de la salle p4
        //p4p2 = p2p4
        //p4p3 = p3p4

        //Portes de la salle p5
        //p5p1 = p1p5
        Passage p5p6 = usinePassagePiece.newPassage(Direction.EST,p5,Direction.OUEST,p6);

        //Portes de la salle p6
        //p6p5 = p5p6
        Passage p6p7 = usinePassagePiece.newPassage(Direction.EST,p6,Direction.OUEST,p7);

        //Portes de la salle p7
        //p7p6 = p6p7
        Passage p7p8 = usinePassagePiece.newPassage(Direction.EST,p7,Direction.OUEST,p8);

        //Portes de la salle p8
        //p8p7 = p7p8
        Passage p8p9 = usinePassagePiece.newPassage(Direction.NORD,p8,Direction.SUD,p9);

        //Portes de la salle p9
        //p9p3 = p3p9
        //p9p8 = p8p9
        System.out.print("Création du dongeon.\n");


        //Une usinePassagePiece pour produire des trucs.
		TrucFactory usineTruc = new TrucFactoryNP();
        Truc t0 = usineTruc.newTruc(TypeTruc.ALCOOL,"une bouteille de rhum hors d'âge");
        Truc t1 = usineTruc.newTruc(TypeTruc.ALCOOL,"une bouteille de rhum hors d'âge");
        Truc t8 = usineTruc.newTruc(TypeTruc.GOODIES,"des cates yu-gi-oh");
        
        if(p0.addTruc(t0)&&p0.addTruc(t1)&&p0.addTruc(t8)) System.out.println("objets ajouté au pieces");


        //Creation de jouer: 
        Joueur j = new JoueurNP();
		j.setPiece(p0);     //on met le jouer en piece p0
        System.out.print("Création du joueur.\n");


        // Créer l'inventaire du jour pour tester
        Truc t3 = usineTruc.newTruc(TypeTruc.EAU,"une gourde d'eau");
		Truc t4 = usineTruc.newTruc(TypeTruc.GOODIES,"une bourse en cuir avec 10 euros");	
        Truc t5 = usineTruc.newTruc(TypeTruc.GOODIES,"une bourse en cuir avec 10 euros");
        
        if(j.addTruc(t3)&&j.addTruc(t4)&&j.addTruc(t5)) System.out.println("objets ajouté au pieces");


        // Tests!
        System.out.println("==========================");
		// description pièce du joueur et l'inventaire de la piece. Avec un test sur l'inventaire du joueur.
        System.out.print(j.getPiece().getDescription());
        System.out.print(j.getDescription());
        System.out.println("\n==========================");
        
        // déplacement
        // Passage p = j.getPiece().getPassage(Direction.OUEST);//c'est le passage p0p1

        // System.out.println("==========================");
		// System.out.print("Le joueur va à l'ouest.\n");
		// j.setPiece(p.getAutrePiece(j.getPiece()));       // le joueur est dans la pièce p1
		// System.out.print(j.getPiece().getDescription());
		// System.out.print(j.getDescription());
        // System.out.println("==========================");
        
        MainFrame fenetre = new MainFrame();
        MainController controller = new MainController();
       /* JPanel test = fenetre.getPanelTopLeft();
        JLabel testLabel = new JLabel("test");
        testLabel.setHorizontalAlignment(SwingConstants.CENTER);

        test.add(testLabel, BorderLayout.CENTER);*/
        fenetre.setVisible(true);

        CardLayout cartes = new CardLayout();
<<<<<<< HEAD
        JPanel test2 = fenetre.getPanelTopLeft();
        test2.setLayout(cartes);
=======
        JPanel test2 = new JPanel(cartes);
>>>>>>> 2a1f1bd956ed0be7a733f4d01e907f862560e9fe
        Dimension d = test2.getSize();
                test2.setPreferredSize(new Dimension(400, 200));
        System.out.println(d.getWidth());
        System.out.println(d.getHeight());
        System.out.println("Working Directory = " + System.getProperty("user.dir"));
        String directory = "src/fr/iutfbleau/projetIHM2020FI2/test_Costa/";
        File dir = new File(directory);
        String[] img = dir.list();
        String[] images = new String[img.length];
        int k = 0;
        for (int l = 0; l < img.length; l++) {

            if (img[l].endsWith(".png")) {
                System.out.println(img[l]);
                images[k] = img[l];
                k = k + 1;
            }  

        }
        for (int i = 0; i < 2; i++) {
            if (images[i] != null) {
             d = test2.getSize();
        System.out.println(d.getWidth());
        System.out.println(d.getHeight());   
            System.out.println(directory + images[i]);
        //ImageIcon image = controller.addImage(directory + images[i], d.getWidth(), d.getHeight());
            ImageIcon image = controller.addImage(directory + images[i], d.getWidth(), d.getHeight());
        test2.add(new JLabel(image), BorderLayout.CENTER);
        test2.setBackground(Color.red);
    }
    }
        cartes.first(test2);



    }
}
