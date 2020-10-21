package fr.iutfbleau.projetIHM2020FI2.test_Costa;

import java.io.*;
import java.awt.*;
import javax.swing.*;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;


public class MainController {

	public ImageIcon addImage(String s, double w, double h) {

	BufferedImage img = null;
    try {
        img = ImageIO.read(new File(s));
        Image image = img.getScaledInstance((int)w, (int)h,
            Image.SCALE_SMOOTH);
        ImageIcon fin = new ImageIcon(image);
        return fin;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
	}
}