import javax.swing.*;
import java.awt.*;
import java.lang.Math.*;

import java.awt.event.*;

public class Keyboard implements KeyListener {
	private DessinWire wire;
	private double speed;
	private double rotationZ;
	private double rotation;
	private Position camPosition;
	public Keyboard(DessinWire w, double d, Position c) {
		this.wire = w;
		this.camPosition = c;
		this.speed = 0.1;
		this.rotationZ = d;
		this.rotation = 1;
	}



	public void keyPressed(KeyEvent e) {
		this.rotationZ = this.wire.getDirection();  
		switch(e.getKeyCode()) {
			case KeyEvent.VK_UP: this.wire.moveUp(this.speed); break;
			case KeyEvent.VK_DOWN: this.wire.moveDown(this.speed); break;
			case KeyEvent.VK_D:
				this.wire.right(this.rotation);

			break;
			case KeyEvent.VK_Q:
					this.wire.left(this.rotation);

			break;
			case KeyEvent.VK_RIGHT:  this.wire.moveRight(this.speed); break; 
			case KeyEvent.VK_LEFT: this.wire.moveLeft(this.speed); break;
		}	 

	} 

	public void keyReleased(KeyEvent e) {  
	}  
	public void keyTyped(KeyEvent e) {  
	}   


}