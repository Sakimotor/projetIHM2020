package fr.iutfbleau.projetIHM2020FI2.ToWork;

import fr.iutfbleau.projetIHM2020FI2.API.*;
import fr.iutfbleau.projetIHM2020FI2.MP.*;

import java.util.Iterator;

import javax.swing.JOptionPane;

/*
* Classe qui s'occupe du donjon et ce qui y est relatif (gestion des salles, passages, trucs, et du joueur)
*/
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

    private Joueur j;
    private MainFrame frame;
    private MapFrame map;
    private int direcRotation;

    private TrucFactory usineTruc;
    private Inventory inv;

    private int sorties;

    public DongeonCreator() {
        PassagePieceFactory usinePassagePiece = new PassagePieceFactoryMP();
        this.sorties = 0;
        this.direcRotation = 0;

        // Illustration de l'exemple de dongeon
        //
        // [NB. les passages pourraient être des couloir arbitraires, pouvant se
        // croiser.]
        //
        // p2 - p4
        // | | .
        // p1 - p0 - p3 - p9
        // | |
        // p5 - p6 - p7 - p8

        // Creation des pieces et leurs passages:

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

        // portes de la salle p0
        usinePassagePiece.newPassage(Direction.OUEST, p0, Direction.EST, p1);
        Passage p0p2 = usinePassagePiece.newPassage(Direction.NORD, p0, Direction.SUD, p2);
        p0p2.setEtatPassage(EtatPassage.LOCKED);
        usinePassagePiece.newPassage(Direction.EST, p0, Direction.OUEST, p3);

        // Portes de la salle p1
        usinePassagePiece.newPassage(Direction.SUD, p1, Direction.NORD, p5);

        // Portes de la salle p2
        usinePassagePiece.newPassage(Direction.EST, p2, Direction.OUEST, p4);

        // Portes de la salle p3
        usinePassagePiece.newPassage(Direction.NORD, p3, Direction.SUD, p4);
        usinePassagePiece.newPassage(Direction.EST, p3, Direction.OUEST, p9);

        // Portes de la salle p4

        // Portes de la salle p5
        usinePassagePiece.newPassage(Direction.EST, p5, Direction.OUEST, p6);

        // Portes de la salle p6
        usinePassagePiece.newPassage(Direction.EST, p6, Direction.OUEST, p7);

        // Portes de la salle p7
        usinePassagePiece.newPassage(Direction.EST, p7, Direction.OUEST, p8);

        // Portes de la salle p8
        usinePassagePiece.newPassage(Direction.NORD, p8, Direction.SUD, p9);

        // Portes de la salle p9
        System.out.print("Création du dongeon.\n");

        // Creation de jouer:
        this.j = new JoueurMP();
        this.j.setPiece(p0); // on met le jouer en piece p0
        System.out.print("Création du joueur.\n");

        // Une usinePassagePiece pour produire des trucs.
        usineTruc = new TrucFactoryMP();
        Truc t0 = usineTruc.newTruc(TypeTruc.ALCOOL, "une bouteille de rhum hors d'âge");
        Truc t1 = usineTruc.newTruc(TypeTruc.CLE, "une clé en bronze");
        Truc t2 = usineTruc.newTruc(TypeTruc.EAU, "une cruche d'eau");
        Truc t3 = usineTruc.newTruc(TypeTruc.EAU, "une gourde d'eau");
        Truc t4 = usineTruc.newTruc(TypeTruc.EAU, "de l'eau");
        Truc t5 = usineTruc.newTruc(TypeTruc.EAU, "du Cola coupé à l'eau");
        Truc t6 = usineTruc.newTruc(TypeTruc.GOODIES, "une bourse en cuir avec 10 euros");
        Truc t7 = usineTruc.newTruc(TypeTruc.GOODIES, "une bourse en cuir avec 10 euros");
        Truc t8 = usineTruc.newTruc(TypeTruc.GOODIES, "une bourse en cuir avec 10 euros");
        Truc t9 = usineTruc.newTruc(TypeTruc.GOODIES, "une bourse en cuir avec 10 euros");
        Truc t10 = usineTruc.newTruc(TypeTruc.GOODIES, "une bourse en cuir avec 10 euros");
        Truc t11 = usineTruc.newTruc(TypeTruc.GOODIES, "une bourse en cuir avec 10 euros");

        if (this.p0.addTruc(t0) && this.p0.addTruc(t1) && this.p0.addTruc(t2) && this.p0.addTruc(t3)
                && this.p0.addTruc(t4) && this.p0.addTruc(t5) && this.p3.addTruc(t6) && this.p5.addTruc(t7)
                && this.p4.addTruc(t8) && this.p2.addTruc(t9) && this.p6.addTruc(t10) && this.p8.addTruc(t11)) {
            System.out.print("Ajout des objets dans les pièces du dongeon.\n");
        }
        this.map = new MapFrame(null);
    }

    /**
     * Méthode qui récupère la pièce où se trouve le joueur actuellement
     * 
     * @return Piece
     */
    public Piece getCurrentPiece() {
        return this.j.getPiece();
    }

    public Piece getPieceOfDungeon(int a)
    {
        switch (a)
        {
            case 0:
                return this.p0;
            case 1:
                return this.p1;
            case 2:
                return this.p2;
            case 3:
                return this.p3;
            case 4:
                return this.p4;
            case 5:
                return this.p5;
            case 6:
                return this.p6;
            case 7:
                return this.p7;
            case 8:
                return this.p8;
            case 9:
                return this.p9;
        }
        return null;
    }

    public boolean isThisPiece(Piece p)
    {
        if(p == this.j.getPiece())
        {
            return true;
        }else return false;
    }

    /**
     * Méthode pour récupérer la fenêtre du jeu du main jusqu'à cette classe
     * 
     * @param f
     */
    public void setMainFrame(MainFrame f) {
        this.frame = f;
        this.inv = new Inventory(this.frame, this);
        this.inv.setup();
        System.out.print("Création des objets.\n");

    }

    /**
     * Méthode pour transférer fenêtre active vers d'autres classes
     * 
     * @return MainFrame
     */
    public MainFrame getFrame() {
        return this.frame;

    }

    /**
     * Méthode qui renvoie les données de la carte vers d'autres classes
     * 
     * @return MapFrame
     */
    public MapFrame getMap() {
        return this.map;
    }

    /*
     * Méthode qui met à jour les données relatives au jeu
     */
    public void updateView() {
        Passage trouvenord;
        Passage trouvesud;
        Passage trouveouest;
        Passage trouveest;
        // Mise à jour des "logs" du jeu
        StringBuilder sb = new StringBuilder();
        String logging = this.getCurrentPiece().getDescription();
        for (int i = 0; i < logging.length(); i++) {
            if (i > 0 && (i % 190 == 0)) {
                if (logging.charAt(i) != ' ')
                    sb.append("-<br>-");
                else
                    sb.append("<br>");
            }

            sb.append(logging.charAt(i));
        }
        this.frame.logJeu(sb.toString());

        // Reconnaissance des passages de la pièce actuelle
        Piece p = this.getCurrentPiece();
        this.sorties = p.combienPassages();
        trouvenord = p.getPassage(Direction.NORD);
        trouvesud = p.getPassage(Direction.SUD);
        trouveouest = p.getPassage(Direction.OUEST);
        trouveest = p.getPassage(Direction.EST);

        // Affichage d'une image selon les passages présents. A faire : gestion de la
        // rotation de la vue du joueur
        if (this.direcRotation == 0) {
            if (this.sorties == 1) {
                if (trouvenord != null)
                    this.frame.setCartes(0);
                else if (trouvesud != null)
                    this.frame.setCartes(7);
                else if (trouveouest != null)
                    this.frame.setCartes(2);
                else if (trouveest != null)
                    this.frame.setCartes(1);

            } else if (this.sorties == 2) {
                if (trouvenord != null) {
                    if (trouveouest != null) {
                        if (trouveest != null) {
                            this.frame.setCartes(6);
                        } else {
                            this.frame.setCartes(4);
                        }

                    } else {
                        this.frame.setCartes(3);
                    }
                } else {
                    if (trouvesud == null) {
                        if (trouveouest != null) {
                            if (trouveest != null) {
                                this.frame.setCartes(5);
                            } else {
                                this.frame.setCartes(2);
                            }
                        } else {
                            if (trouveest != null)
                                this.frame.setCartes(1);
                            else
                                this.frame.setCartes(7);
                        }
                    } else {
                        if (trouveouest != null) {
                            if (trouveest != null) {
                                this.frame.setCartes(10);
                            } else {
                                this.frame.setCartes(9);
                            }
                        } else {
                            if (trouveest != null)
                                this.frame.setCartes(8);
                            else
                                this.frame.setCartes(7);
                        }

                    }
                }
            }

            else {
                if (trouvesud == null)
                    this.frame.setCartes(6);
                else
                    this.frame.setCartes(10);
            }

        } else if (this.direcRotation == 1) {
            if (this.sorties == 1) {
                if (trouveest != null)
                    this.frame.setCartes(0);
                else if (trouveouest != null)
                    this.frame.setCartes(7);
                else if (trouvenord != null)
                    this.frame.setCartes(2);
                else if (trouvesud != null)
                    this.frame.setCartes(1);

            } else if (this.sorties == 2) {
                if (trouveest != null) {
                    if (trouvenord != null) {
                        if (trouvesud != null) {
                            this.frame.setCartes(6);
                        } else {
                            this.frame.setCartes(4);
                        }

                    } else {
                        this.frame.setCartes(3);
                    }
                } else {
                    if (trouveouest == null) {
                        if (trouvenord != null) {
                            if (trouvesud != null) {
                                this.frame.setCartes(5);
                            } else {
                                this.frame.setCartes(2);
                            }
                        } else {
                            if (trouvesud != null)
                                this.frame.setCartes(1);
                            else
                                this.frame.setCartes(7);
                        }
                    } else {
                        if (trouvenord != null) {
                            if (trouvesud != null) {
                                this.frame.setCartes(10);
                            } else {
                                this.frame.setCartes(9);
                            }
                        } else {
                            if (trouvesud != null)
                                this.frame.setCartes(8);
                            else
                                this.frame.setCartes(7);
                        }

                    }
                }
            }

            else {
                if (trouveouest == null)
                    this.frame.setCartes(6);
                else
                    this.frame.setCartes(13);
            }
        } else if (this.direcRotation == 2) {
            if (this.sorties == 1) {
                if (trouvesud != null)
                    this.frame.setCartes(0);
                else if (trouvenord != null)
                    this.frame.setCartes(7);
                else if (trouveest != null)
                    this.frame.setCartes(2);
                else if (trouveouest != null)
                    this.frame.setCartes(1);

            } else if (this.sorties == 2) {
                if (trouvesud != null) {
                    if (trouveest != null) {
                        if (trouveouest != null) {
                            this.frame.setCartes(6);
                        } else {
                            this.frame.setCartes(4);
                        }

                    } else {
                        this.frame.setCartes(3);
                    }
                } else {
                    if (trouvenord == null) {
                        if (trouveest != null) {
                            if (trouveouest != null) {
                                this.frame.setCartes(5);
                            } else {
                                this.frame.setCartes(2);
                            }
                        } else {
                            if (trouveouest != null)
                                this.frame.setCartes(1);
                            else
                                this.frame.setCartes(7);
                        }
                    } else {
                        if (trouveest != null) {
                            if (trouveouest != null) {
                                this.frame.setCartes(10);
                            } else {
                                this.frame.setCartes(9);
                            }
                        } else {
                            if (trouveouest != null)
                                this.frame.setCartes(8);
                            else
                                this.frame.setCartes(7);
                        }

                    }
                }
            }

            else {
                if (trouvenord == null)
                    this.frame.setCartes(6);
                else
                    this.frame.setCartes(10);
            }

        } else {
            if (this.sorties == 1) {
                if (trouveouest != null)
                    this.frame.setCartes(0);
                else if (trouveest != null)
                    this.frame.setCartes(7);
                else if (trouvesud != null)
                    this.frame.setCartes(2);
                else if (trouvenord != null)
                    this.frame.setCartes(1);

            } else if (this.sorties == 2) {
                if (trouveouest != null) {
                    if (trouvesud != null) {
                        if (trouvenord != null) {
                            this.frame.setCartes(6);
                        } else {
                            this.frame.setCartes(4);
                        }

                    } else {
                        this.frame.setCartes(3);
                    }
                } else {
                    if (trouveest == null) {
                        if (trouvesud != null) {
                            if (trouvenord != null) {
                                this.frame.setCartes(5);
                            } else {
                                this.frame.setCartes(2);
                            }
                        } else {
                            if (trouvenord != null)
                                this.frame.setCartes(1);
                            else
                                this.frame.setCartes(7);
                        }
                    } else {
                        if (trouvesud != null) {
                            if (trouvenord != null) {
                                this.frame.setCartes(10);
                            } else {
                                this.frame.setCartes(9);
                            }
                        } else {
                            if (trouvenord != null)
                                this.frame.setCartes(8);
                            else
                                this.frame.setCartes(7);
                        }

                    }
                }
            }

            else {
                if (trouveest == null)
                    this.frame.setCartes(6);
                else
                    this.frame.setCartes(12);
            }

        }
    }

    /*
     * Méthode qui gère le ramassage d'un objet par le joueur
     */
    public void ramasserObjet() {
        Iterator<Truc> objets = this.j.getPiece().getTrucs();
        if (j.combienTrucs() > 100)
            JOptionPane.showMessageDialog(this.frame,
                    "Votre inventaire est rempli, veuillez libérer\n une case avant de ramasser autre chose !",
                    "Inventaire Rempli", JOptionPane.ERROR_MESSAGE);
        boolean ramasser = false;
        while (objets.hasNext() && !ramasser) {
            Truc t = objets.next();
            int retour = JOptionPane.showConfirmDialog(this.frame, "Voulez-vous ramasser " + t.getDescription() + " ?",
                    "Ramasser ?", JOptionPane.YES_NO_OPTION);
            if (retour == 0) {
                ramasser = true;
                this.j.addTruc(t);
                this.j.getPiece().removeTruc(t);
                updateView();
                this.inv.setup();
            }
        }

    }

    /**
     * Méthode servant à jeter un objet de l'inventaire
     * 
     * @param i
     */
    public void useclef(Passage p) {
        Iterator<Truc> objets = this.j.getTrucs();
        boolean tej = false;
        while (objets.hasNext() && !tej) {
            Truc t = objets.next();
            if (t.getTypeTruc() == TypeTruc.CLE) {
                tej = true;
                this.getFrame().logJeu("Le joueur ouvre le passage.");
                p.setEtatPassage(EtatPassage.OPEN);
                this.j.removeTruc(t);
                updateView();
                this.inv.setup();
            }
        }
        if (!tej)
            JOptionPane.showMessageDialog(this.getFrame(), "Vous ne possédez pas d'objet de ce type !", "Erreur",
                    JOptionPane.ERROR_MESSAGE);

    }

    /**
     * Méthode qui renvoie à d'autres classes le Joueur actuel
     * 
     * @return Joueur
     */
    public Joueur getJoueur() {
        return this.j;
    }

    /**
     * @return Direction
     */
    public Direction getDirection() {
        if (this.direcRotation == 0)
            return Direction.NORD;
        else if (this.direcRotation == 1)
            return Direction.EST;
        else if (this.direcRotation == 2)
            return Direction.SUD;
        else
            return Direction.OUEST;
    }

    public void droite() {
        this.direcRotation++;
        if (this.direcRotation > 3)
            this.direcRotation = 0;
        updateView();
        this.inv.changerDirection();

    }

    public void gauche() {
        this.direcRotation--;
        if (this.direcRotation < 0)
            this.direcRotation = 3;
        updateView();
        this.inv.changerDirection();
    }

    public void retourner() {
        this.direcRotation = this.direcRotation + 2;
        this.direcRotation = this.direcRotation % 4;
        updateView();
        this.inv.changerDirection();
    }

    /**
     * Méthode utilisée pour changer de pièce selon le passage emprunté
     * 
     * @param p
     */
    public void setPiece(Passage p) {
        // Affichage d'un message qui informe qu'il y a des objets à ramasser dans la
        // salle actuelle
        if (this.j.getPiece().combienTrucs() == 1)
            JOptionPane.showMessageDialog(this.frame, "La pièce dans laquelle vous vous situez\ncontient un objet !",
                    "Objets à ramasser", JOptionPane.INFORMATION_MESSAGE);
        else if (this.j.getPiece().combienTrucs() > 1)
            JOptionPane.showMessageDialog(this.frame,
                    "La pièce dans laquelle vous vous situez\ncontient plusieurs objets !", "Objets à ramasser",
                    JOptionPane.INFORMATION_MESSAGE);

        this.j.setPiece(p.getAutrePiece(j.getPiece()));
        updateView();
        Iterator<Piece> listepieces = j.getVisited();
        this.map.updateMap(listepieces, p);
    }
}