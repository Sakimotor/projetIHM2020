package fr.iutfbleau.projetIHM2020FI2.test_Costa;

import java.awt.event.*;

public class Keyboard implements KeyListener {
	private DessinWire wire;
	private double speed;
	private double rotation_speed;
	private double rotationZ;
	public Keyboard(DessinWire w, double d) {
		this.wire = w;
		this.speed = 0.5;
		this.rotation_speed = 90;
		this.rotationZ = d;
	}



	public void keyPressed(KeyEvent e) {
		this.rotationZ = this.wire.getDirection();  
		switch(e.getKeyCode()) {
			case KeyEvent.VK_Z: this.wire.moveUp(this.speed); break;
			case KeyEvent.VK_S: this.wire.moveDown(this.speed); break;
			case KeyEvent.VK_D:  this.wire.moveRight(this.speed); break; 
			case KeyEvent.VK_Q: this.wire.moveLeft(this.speed); break;
			case KeyEvent.VK_UP: this.wire.moveUp(this.speed); break;
			case KeyEvent.VK_DOWN: this.wire.moveDown(this.speed); break;
			case KeyEvent.VK_LEFT: this.rotationZ += this.rotation_speed*2*this.wire.getFOV()/this.wire.getScreenWidth()*4; this.wire.setDirection(this.rotationZ, 1, this.rotation_speed);break;
			case KeyEvent.VK_RIGHT: this.rotationZ -= this.rotation_speed*2*this.wire.getFOV()/this.wire.getScreenWidth()*4;this.wire.setDirection(this.rotationZ, 0, this.rotation_speed);break;
		}	 

	} 

	public void keyReleased(KeyEvent e) {
		//  
	}  
	public void keyTyped(KeyEvent e) {
		//  
	}   


}