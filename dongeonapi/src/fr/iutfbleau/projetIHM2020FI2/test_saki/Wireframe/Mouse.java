import java.awt.event.*;

public class Mouse implements MouseMotionListener {
	private DessinWire wire;
	private double rotationZ;
	private double mouseX;
	public Mouse(DessinWire w, double d) {
		this.mouseX = 0;
		this.wire = w;
		this.rotationZ = d;
	}


	public void mouseDragged(MouseEvent e)	{ 
		//inutile 
	}  


	public void mouseMoved(MouseEvent e) {
		this.rotationZ = this.wire.getDirection();
		if (e.getX() != this.mouseX) {
			this.rotationZ += (this.mouseX - e.getX())*2*this.wire.getFOV()/this.wire.getScreenWidth()*4;
			//this.wire.setDirection(this.rotationZ);
			this.mouseX = e.getX();
 	
		}
 

	} 





}