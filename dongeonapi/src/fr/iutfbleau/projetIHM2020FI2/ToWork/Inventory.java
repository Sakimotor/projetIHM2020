package fr.iutfbleau.projetIHM2020FI2.ToWork;

import java.awt.Color;
import java.awt.Font;
import java.util.Iterator;

import javax.swing.*;

import fr.iutfbleau.projetIHM2020FI2.API.*;

/*
* Classe qui gère l'inventaire du joueur
*/
public class Inventory{
    private MainFrame frame;
    private JLabel[] items;
    private JPanel panel;
    private JButton save;
    private JButton load;
    private JButton map;
    private JButton drop;
    private JLabel cardinal;
    private Iterator<Truc> listetrucs;
    private DongeonCreator donjon;
    private Joueur jouj;
	public Inventory(MainFrame f, DongeonCreator d)
	{
		this.frame = f;
        this.panel = frame.getPanelTopRight();
        this.items = new JLabel[4];
        this.donjon = d;
        this.jouj = donjon.getJoueur();
        for (int i=0;i<4 ;i++ ) {
            this.items[i] = new JLabel();
            this.items[i].setName("obj"+i);
            this.items[i].setBorder(BorderFactory.createEtchedBorder());
            this.items[i].setFont(new Font("Arial", Font.BOLD, 27));
            this.items[i].setHorizontalAlignment(JLabel.CENTER);
            this.panel.add(items[i]);
            this.items[i].addMouseListener(new InventoryListener(this));
        }
        this.panel.add(Box.createHorizontalStrut(1));
        this.save = new JButton("Sauvegarder La Partie");
        this.save.setFocusPainted(false);
        this.save.setBackground(new Color(230, 227, 255));
		this.save.setForeground(Color.BLACK);
        this.panel.add(this.save);
        this.load = new JButton("Charger La Partie");
        this.load.setFocusPainted(false);
        this.load.setBackground(new Color(230, 227, 255));
		this.load.setForeground(Color.BLACK);
        this.panel.add(this.load);
        this.map = new JButton("Afficher la Carte");
        this.map.setFocusPainted(false);
        this.map.setBackground(new Color(230, 227, 255));
		this.map.setForeground(Color.BLACK);
        this.panel.add(this.map);
        this.drop = new JButton("Relâcher un objet");
        this.drop.setFocusPainted(false);
        this.drop.setBackground(new Color(230, 227, 255));
		this.drop.setForeground(Color.BLACK);
        this.panel.add(this.drop);

        this.save.addActionListener(new ButtonListener(this.donjon));
        this.load.addActionListener(new ButtonListener(this.donjon));
        this.map.addActionListener(new ButtonListener(this.donjon));
        this.drop.addActionListener(new ButtonListener(this.donjon));


        this.cardinal = new JLabel("Direction : NORD");
        this.cardinal.setFont(new Font("Arial", Font.BOLD, 35));
        this.cardinal.setHorizontalAlignment(JLabel.CENTER);
        this.panel.add(this.cardinal);


    }

    /*
    * Méthode qui met à jour la liste d'objets de l'inventaire
    */
    public void setup() {
        this.jouj = donjon.getJoueur();
        this.listetrucs = this.jouj.getTrucs();
        int i = 0;
        int compteuralcool = 0;
        int compteurgoodies = 0;
        int compteurcle = 0;
        int compteureau = 0;
        while (this.listetrucs.hasNext()) {
            Truc t = this.listetrucs.next();
            if (t.getTypeTruc() == TypeTruc.ALCOOL) { 
                compteuralcool = compteuralcool + 1;
            }
            else if (t.getTypeTruc() == TypeTruc.GOODIES) { 
                compteurgoodies = compteurgoodies + 1;
            }
            else if (t.getTypeTruc() == TypeTruc.CLE) { 
                compteurcle = compteurcle + 1;
            }
            else if (t.getTypeTruc() == TypeTruc.EAU) {
                compteureau = compteureau + 1;
            }
            
            i = i + 1 ;
        }
        this.items[0].setForeground(Color.red);
        this.items[0].setText("Alcool: " + compteuralcool);
        this.items[1].setForeground(Color.black);
        this.items[1].setText("Goodies: " + compteurgoodies);
        this.items[2].setForeground(new Color(227, 190, 89));
        this.items[2].setText("Clés: " + compteurcle);
        this.items[3].setForeground(Color.blue);
        this.items[3].setText("Eau: " + compteureau);

    }
    

    public void changerDirection() {
        if (this.donjon.getDirection() == Direction.NORD) this.cardinal.setText("Direction : NORD");
        else if (this.donjon.getDirection() == Direction.EST) this.cardinal.setText("Direction : EST");
        else if (this.donjon.getDirection() == Direction.SUD) this.cardinal.setText("Direction : SUD");
       else this.cardinal.setText("Direction : OUEST");
    }

    
    /**
     * Méthode utilisée lorsqu'un joueur veut agir avec un objet de son inventaire 
     * @param j
     */
    public void utiliserObjet(int j){
        this.jouj = donjon.getJoueur();
        this.listetrucs = this.jouj.getTrucs();
        boolean used = false;
        while (this.listetrucs.hasNext() && !used) {
        Truc t = this.listetrucs.next();
        if (j == 0 && t.getTypeTruc() == TypeTruc.ALCOOL) { this.jouj.agir(t);
        System.out.println("Action: alcool");
        used = true; 
        }
        else if (j == 1 && t.getTypeTruc() == TypeTruc.GOODIES) { 
            System.out.println("Action: goodies");
            JOptionPane.showMessageDialog( this.frame, 
        "Les goodies sont inutilisables et ne servent qu'à\nla collection !","Erreur utilisation de goodie", JOptionPane.ERROR_MESSAGE); 
            used = true; 
            }
        else if (j == 2 && t.getTypeTruc() == TypeTruc.CLE) {
            System.out.println("Action: clé");
            JOptionPane.showMessageDialog( this.frame, 
        "Les clés sont utilisées automatiquement pour ouvrir\nun passage verrouillé !","Erreur utilisation de clé", JOptionPane.ERROR_MESSAGE); 
            used = true; 
            }
        else if (j == 3 && t.getTypeTruc() == TypeTruc.EAU) { this.jouj.agir(t);
            System.out.println("Action: eau"); 
            used = true; 
            }
        }
        setup();
    }



}