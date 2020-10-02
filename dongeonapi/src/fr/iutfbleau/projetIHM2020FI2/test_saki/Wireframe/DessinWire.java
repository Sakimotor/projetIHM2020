import javax.swing.*;
import java.awt.*;
import java.lang.Math.*;
import javax.swing.Timer;

public class DessinWire extends JComponent {

	private double fov;
	private double screenWidth;
	private	double screenHeight;
	private Rectangle d;
	private Position camPosition;
	private double rotationZ;
	private double offsetX;
	private double offsetY;

	public DessinWire(JFrame frame){
		this.camPosition = new Position(0, -2,0);
		this.rotationZ = Math.PI/8;
		this.fov = Math.PI/2;
		this.d = frame.getBounds();
		this.offsetX = 0.064;
		this.offsetY = -0.07;
		
		if (this.d.getWidth() >= this.d.getHeight()) {
			this.screenWidth =  this.d.getWidth();
			this.screenHeight = this.d.getHeight();
		}
		else {
			this.screenWidth =  this.d.getHeight();
			this.screenHeight = this.d.getWidth();
		}

	}

	@Override
	protected void paintComponent(Graphics pinceau) {
   		// obligatoire : on crée un nouveau pinceau pour pouvoir le modifier plus tard
		Graphics secondPinceau = pinceau.create();
    	// obligatoire : si le composant n'est pas censé être transparent
		if (this.isOpaque()) {
			secondPinceau.setColor(this.getBackground());
			secondPinceau.fillRect(0, 0, this.getWidth(), this.getHeight());
		}
    	// maintenant on dessine ce que l'on veut
		secondPinceau.setColor(this.getForeground());
		secondPinceau.drawLine((int)this.screenWidth/2-5, (int)this.screenHeight/2,(int)this.screenWidth/2+5, (int)this.screenHeight/2);
		secondPinceau.drawLine((int)this.screenWidth/2, (int)this.screenHeight/2-5,(int)this.screenWidth/2, (int)this.screenHeight/2+5);

		Cube cube = new Cube(new Position(6, 0, 0), 2);
		Wire[] wires = cube.getWires();
		for( int i = 0; i < wires.length; i++){
			//projection of start and endpoints to camera
			Position camPosStart = toCamCoords(wires[i].getStart());
			Position camPosEnd = toCamCoords(wires[i].getEnd());
			Position drawStart = pointOnCanvas(camPosStart);
			Position drawEnd = pointOnCanvas(camPosEnd);
			//drawing lines on screen
			secondPinceau.drawLine((int)drawStart.getX(), (int)drawStart.getY(),(int) drawEnd.getX(),(int) drawEnd.getY());

		}


	}


	public Position pointOnCanvas(Position pos){
		double angleH = Math.atan2(pos.getY(), pos.getX());
		double angleV = Math.atan2(pos.getZ(), pos.getX());
		angleH/=Math.abs(Math.cos(angleH));
		angleV/=Math.abs(Math.cos(angleV));
		return new Position(this.screenWidth/2-angleH*this.screenWidth/this.fov, this.screenHeight/2-angleV*this.screenWidth/this.fov, 0); 
	}

	public Position toCamCoords(Position pos){
		Position rPos = new Position(pos.getX()-this.camPosition.getX(), pos.getY()-this.camPosition.getY(), pos.getZ()-this.camPosition.getZ());
		//calculating rotation
		double rx=rPos.getX();
	    double ry=rPos.getY();
		double rz=rPos.getZ();
		//rotation z-axis
		rPos.setX((rx*Math.cos(-this.rotationZ)-ry*Math.sin(-this.rotationZ)));
		rPos.setY((rx*Math.sin(-this.rotationZ)+ry*Math.cos(-this.rotationZ)));

		return rPos; 
	}



 public double getDirection(){
 	return this.rotationZ;

	}


public Position getCamPosition() {

	return this.camPosition;
}
public double getCamX() {
	return this.camPosition.getX();
}

public void setCamX(double x) {
	this.camPosition.setX(this.camPosition.getX() + x);

}	

public void setCamY(double y) {
	this.camPosition.setY(this.camPosition.getY() + y);

}	


public void moveUp(double s) {

	 this.camPosition.move(s*Math.cos(this.rotationZ), s*Math.sin(this.rotationZ), 0);
}


public void moveDown(double s) {

	 this.camPosition.move(-s*Math.cos(this.rotationZ), -s*Math.sin(this.rotationZ), 0);
}

public void moveLeft(double s) {

	this.camPosition.move(-s*Math.sin(this.rotationZ), s*Math.cos(this.rotationZ), 0);
}

public void moveRight(double s) {

	 this.camPosition.move(s*Math.sin(this.rotationZ), -s*Math.cos(this.rotationZ), 0);
}


	public void setDirection(double d){
		this.rotationZ += d * fov/this.screenWidth*4;
		// if (d > 0) this.camPosition.setX(this.camPosition.getX() + d*0.05);
		// else this.camPosition.setX(this.camPosition.getX() - d*0.05);
		while(this.rotationZ>=2*Math.PI) this.rotationZ-=2*Math.PI;
  while(this.rotationZ<2*Math.PI) this.rotationZ+=2*Math.PI;
		System.out.println(this.rotationZ * 180/Math.PI - 360);
		repaint(); 
	}

	public void left(double r) {
		setDirection(-r);
		repaint();
	}

	public void right(double r) {
		setDirection(r);
		repaint();

	}


	}