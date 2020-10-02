import javax.swing.*;
import java.awt.*;
import java.lang.Math.*;

import java.awt.event.*;

public class Keyboard implements KeyListener {
	private DessinWire wire;
	private double speed;
	private double rotationZ;
	private double rotation;
	public Keyboard(DessinWire w, double d) {
		this.wire = w;
		this.speed = 0.1;
		this.rotationZ = d;
		this.rotation = 1;
	}



	public void keyPressed(KeyEvent e) {
		this.rotationZ = this.wire.getDirection();  
		switch(e.getKeyCode()) {
			case KeyEvent.VK_UP: this.wire.move(this.speed*Math.cos(this.rotationZ), this.speed*Math.sin(this.rotationZ), 0); break;
			case KeyEvent.VK_DOWN: this.wire.move(-this.speed*Math.cos(this.rotationZ), -this.speed*Math.sin(this.rotationZ), 0); break;
			case KeyEvent.VK_D:
				this.wire.right(this.rotation);

			break;
			case KeyEvent.VK_Q:
					this.wire.left(this.rotation);

			break;
			case KeyEvent.VK_RIGHT:  this.wire.move(this.speed*Math.sin(this.rotationZ), -this.speed*Math.cos(this.rotationZ), 0); break; 
			case KeyEvent.VK_LEFT: this.wire.move(-this.speed*Math.sin(this.rotationZ), this.speed*Math.cos(this.rotationZ), 0); break;
		}	 

	} 

	public void keyReleased(KeyEvent e) {  
	}  
	public void keyTyped(KeyEvent e) {  
	}   


}