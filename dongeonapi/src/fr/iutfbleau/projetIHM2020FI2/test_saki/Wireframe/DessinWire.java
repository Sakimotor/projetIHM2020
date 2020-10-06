import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.Color;

import javax.swing.JComponent;
import javax.swing.JFrame;

public class DessinWire extends JComponent {

	/**
	 *
	 */
	private static final long serialVersionUID = 1L;
	private double fov;
	private double screenWidth;
	private	double screenHeight;
	private Rectangle d;
	private Position camPosition;
	private double rotationZ;

	public DessinWire(JFrame frame){
		this.camPosition = new Position(6, 0,0);
		this.rotationZ = Math.PI/2;
		this.fov = Math.PI/2;
		this.d = frame.getBounds();
		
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

		Parallelepiped salle = new Parallelepiped(new Position(6, 0, 0), 10, 0.5);
		Wire[] wires = salle.getWires();
		rotateHalf(wires);

		for( int i = 0; i < wires.length; i++){
			//projection of start and endpoints to camera
			Position camPosStart = toCamCoords(wires[i].getStart());
			Position camPosEnd = toCamCoords(wires[i].getEnd());
			Position drawStart = pointOnCanvas(camPosStart);
			if (i == 0) {
				System.out.println("start: " + "X: " + camPosStart.getX() + " " +  "Y: " +camPosStart.getY() + " " + "Z:" + camPosStart.getZ());
			System.out.println("end: " + "X: " + camPosEnd.getX() + " " +  "Y: " +camPosEnd.getY() + " " + "Z:" + camPosEnd.getZ());
			}

			Position drawEnd = pointOnCanvas(camPosEnd);
			//drawing lines on screen
			switch(i%12){
				case 0: secondPinceau.setColor(Color.red);break;
				case 1: secondPinceau.setColor(Color.blue);break;
				case 2: secondPinceau.setColor(Color.green);break;
				case 3: secondPinceau.setColor(Color.cyan);break;
				case 4: secondPinceau.setColor(Color.darkGray);break;
				case 5: secondPinceau.setColor(Color.magenta);break;
				case 6: secondPinceau.setColor(Color.orange);break;
				case 7: secondPinceau.setColor(Color.pink);break;
				case 8: secondPinceau.setColor(Color.white);break;
				case 9: secondPinceau.setColor(Color.yellow);break;
				case 10: secondPinceau.setColor(Color.black);break;
				case 11: secondPinceau.setColor(Color.black);break;

			}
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
		//rotation z-axis
		rPos.setX((rx*Math.cos(-this.rotationZ)-ry*Math.sin(-this.rotationZ)));
		rPos.setY((rx*Math.sin(-this.rotationZ)+ry*Math.cos(-this.rotationZ)));

		return rPos; 
	}



 public double getDirection(){
 	return this.rotationZ;

	}

public void rotateRight(Wire[] w ) {
	Position start;
	Position end;
	double xs;
	double ys;
	 double zs;
	 double xe;
	 double ye;
	 double ze;
	for (int i = 0; i < w.length; i++) {
		start = w[i].getStart();
		end = w[i].getEnd();
		xs = start.getY();
		ys = start.getX();
		zs = start.getZ();
		xe = end.getY();
		ye = end.getX();
		ze = end.getZ();
		start = new Position(xs, ys, zs);
		end = new Position(xe, ye, ze);
		w[i].setStart(start);
		w[i].setEnd(end);

	}

}

public void rotateHalf(Wire[] w ){

		Position start;
	Position end;
	double xs;
	double ys;
	 double zs;
	 double xe;
	 double ye;
	 double ze;
	for (int i = 0; i < w.length; i++) {
		start = w[i].getStart();
		end = w[i].getEnd();
		xs = -start.getX();
		ys = -start.getY();
		zs = -start.getZ();
		xe = -end.getX();
		ye = -end.getY();
		ze = -end.getZ();
		start = new Position(xs, ys, zs);
		end = new Position(xe, ye, ze);
		w[i].setStart(start);
		w[i].setEnd(end);

	}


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
	 repaint();
}


public void moveDown(double s) {

	 this.camPosition.move(-s*Math.cos(this.rotationZ), -s*Math.sin(this.rotationZ), 0);
	 repaint();
}

public void moveLeft(double s) {

	this.camPosition.move(-s*Math.sin(this.rotationZ), s*Math.cos(this.rotationZ), 0);
	repaint();
}

public void moveRight(double s) {

	 this.camPosition.move(s*Math.sin(this.rotationZ), -s*Math.cos(this.rotationZ), 0);
	 repaint();
}


	public void setDirection(double d, int gauche, double r){
		double rotation_speed = r*0.1;
		int isgauche = gauche;
		this.rotationZ = d;


		while(this.rotationZ>=2*Math.PI) this.rotationZ-=2*Math.PI;
  while(this.rotationZ<2*Math.PI) this.rotationZ+=2*Math.PI;

  System.out.println(this.rotationZ*180/Math.PI-360);

			/*while(this.rotationZ%1.5708 > 0.02 && this.rotationZ%1.5708 < 1.5708 - 0.02 ) {
				if (isgauche == 1) {
				this.rotationZ += rotation_speed*2*getFOV()/getScreenWidth()*4;
				}
				else {
				this.rotationZ -= rotation_speed*2*getFOV()/getScreenWidth()*4;
				}
				try {
					Thread.sleep(25);
				}
				catch (Exception e) {
				}
				
			}*/
			repaint();

		
	}


	public double getFOV() {
		return this.fov;
	}
	
	public double getScreenWidth() {
		return this.screenWidth*(this.screenWidth/600);
	}

	public double getScreenHeight() {
		return this.screenHeight*(this.screenHeight/480);
	}


	}