package fr.iutfbleau.projetIHM2020FI2.ToWork;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import javax.imageio.*;
import java.awt.image.*;
import java.util.Arrays; 

import fr.iutfbleau.projetIHM2020FI2.API.*;
import java.util.regex.*;

/*
* Classe qui s'occupe du dessin en général
*/
public class MainFrame extends JFrame{
	/**
     *
     */
    private static final long serialVersionUID = 1L;
    CardLayout cartes = new CardLayout();
    JLabel logField = new JLabel();
    JPanel panel1 = new JPanel(cartes);
	JPanel panel2 = new JPanel(new GridLayout(10,1));
	JPanel panel3 = new JPanel(new BorderLayout());
    JPanel panel4 = new JPanel(new GridLayout(3,3));

    public MainFrame(DongeonCreator dongeon)
    {
        Dimension d = new Dimension(1600, 900);
		this.setSize(d);
		this.setTitle("Game name to be determined");
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		this.setMinimumSize(d);
		this.setLocation(100, 100);
        this.setLayout(new GridBagLayout());

       
        //Creation des Border pour pouvoir voir la taille exact des panneaux
        this.panel1.setBorder(BorderFactory.createEtchedBorder());
         this.panel1.setLayout(cartes);

        Dimension d2 = new Dimension(1220, 600);
                this.panel1.setPreferredSize(d2);
                String directory = "src/images/";
        File dir = new File(directory);
        String[] img = dir.list();
        String[] images = new String[img.length];
        int k = 0;
        for (int l = 0; l < img.length; l++) {

            if (img[l].endsWith(".png")) {
                images[k] = img[l];
                k = k + 1;
            }  
        }
        Arrays.sort(images);
        for (int i = 0; i < images.length; i++) {
            if (images[i] != null) {
                System.out.println("Image n°" + i + ": " + directory + images[i]);
                BufferedImage imagent = null;
                try {
                    imagent = ImageIO.read(new File(directory + images[i]));
                    Image resize = imagent.getScaledInstance(1282, 714,Image.SCALE_SMOOTH);
                    ImageIcon newicon = new ImageIcon(resize);
                    this.panel1.add(new JLabel(newicon), Integer.toString(i));
                } catch (IOException e) {
                    e.printStackTrace();
                }
            this.panel1.setBackground(Color.red);
            }
        }
        cartes.show(this.panel1, Integer.toString(0));

        this.panel2.setBorder(BorderFactory.createEtchedBorder());

        this.panel3.setBorder(BorderFactory.createEtchedBorder());
        this.panel3.add(this.logField, BorderLayout.NORTH);
        //this.logField.setBorder(new EmptyBorder(20, 30, 0, 0));
        this.logField.setText("<html><body style=\"line-height: 80%;\"><br>");


        this.panel4.setBorder(BorderFactory.createEtchedBorder());

        //Ici c'est ou on fait en sorte que les panneux ont leurs positions correct
        this.getContentPane().add(this.panel1,  
        new GridBagConstraints(0, 0, 2, 2, 5.0, 2.0, GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 0, 0));
        
        this.getContentPane().add(this.panel2,  
        new GridBagConstraints(2, 0, 1, 2, 2.0, 2.0, GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 0, 0));
		
		//deuxieme ligne
        this.getContentPane().add(this.panel3,  
        new GridBagConstraints(0, 2, 2, 1, 5.0, 1.0, GridBagConstraints.WEST, GridBagConstraints.BOTH,new Insets(2, 2, 2, 2), 0, 0));
        
        this.getContentPane().add(this.panel4,  
        new GridBagConstraints(2, 2, 1, 1, 2.0, 1.0, GridBagConstraints.WEST, GridBagConstraints.BOTH, new Insets(2, 2, 2, 2), 0, 0));

		//new GridBagConstraints(columnNumber, rowNumber, columnSpan, rowSpan, columnWeigth, rowWeigth, alignment, fillType, insets, padX, pady);
		

        //Mise en place du CardLayout en haut à gauche

        
        new ButtonPanel(this,dongeon);
    }

    
    /**
     * Méthode qui permet de donner aux autres classes les informations sur le panneau en haut à gauche 
     * @return JPanel
     */
    JPanel getPanelTopLeft()
    {
    	return this.panel1;
    }
    
    /** 
     *  Méthode qui permet de donner aux autres classes les informations sur le panneau en haut à droite 
     * @return JPanel
     */
    JPanel getPanelTopRight()
    {
    	return this.panel2;
    }
    
    /** 
     *  Méthode qui permet de donner aux autres classes les informations sur le panneau en bas à gauche 
     * @return JPanel
     */
    JPanel getPanelBottomLeft()
    {
    	return this.panel3;
    }
    
    /** 
     *  Méthode qui permet de donner aux autres classes les informations sur le panneau en bas à droite
     * @return JPanel
     */
    JPanel getPanelBottomRight()
    {
    	return this.panel4;
    }

    
    /** 
     * Méthode qui permet d'afficher la  bonne image pour le donjon
     * @param i
     */
    public void setCartes(int i) {
       cartes.show(this.panel1, Integer.toString(i));
       System.out.println(i);
    }

    
    /** 
     * Méthode qui s'occupe d'afficher le "logging" sur le panneau en bas à gauche
     * @param s
     */
    public void logJeu(String s){
        Pattern sautligne = Pattern.compile("<br>");
        Matcher chercheligne = sautligne.matcher(this.logField.getText());
        int compteurligne = 0;
        while (chercheligne.find()) compteurligne++;
        //Suppression du log au bout d'un certain nombre de lignes
        if (compteurligne > 4)  {
            this.logField.setText("<html><body style=\"line-height: 80%;\"" + s + "<br>");
        }
        this.logField.setText(this.logField.getText() + s + "<br>");
    }


    public void rendreVisible() {
        this.setVisible(true);
        this.setResizable(false);
  
    }

}