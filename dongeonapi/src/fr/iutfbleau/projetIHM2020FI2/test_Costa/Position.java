package fr.iutfbleau.projetIHM2020FI2.test_Costa;

public class Position{
private double x;

private double y;

private double z;

public Position(double X,double Y,double Z){

this.x=X;

this.y=Y;

this.z=Z;

}


Position relative(double dx, double dy, double dz){
return new Position(this.x+dx, this.y+dy, this.z+dz);

}

public double getX(){
	return this.x;
}

public double getY(){
	return this.y;
}

public double getZ(){
	return this.z;
}

public void  setX(double x) {
	this.x = x;
}

public void  setY(double y) {
	this.y = y;
}

public void  setZ(double z) {
	this.z = z;
}



void move(double dx, double dy, double dz){
  this.x+=dx;
  this.y+=dy;
  this.z+=dz;
}

}