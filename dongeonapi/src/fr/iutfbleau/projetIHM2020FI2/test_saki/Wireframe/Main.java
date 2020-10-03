import javax.swing.*;
import java.awt.*;


public class Main {

	public static void main(String[] args) {
	JFrame fenetre = new JFrame();
    // on configure la fenetre
    fenetre.setPreferredSize(new Dimension(1600, 900));
    fenetre.setLocation(200, 100);
    fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    fenetre.pack();
    DessinWire dessin = new DessinWire(fenetre);
    fenetre.add(dessin);
    Keyboard clavier = new Keyboard(dessin, dessin.getDirection());
    // souris = new Mouse(dessin, dessin.getDirection());
    fenetre.addKeyListener(clavier);
    // fenetre.addMouseMotionListener(souris);
    fenetre.setVisible(true);
	}
}