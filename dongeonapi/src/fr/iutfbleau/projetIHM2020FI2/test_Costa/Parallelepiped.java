package fr.iutfbleau.projetIHM2020FI2.test_Costa;

public class Parallelepiped{
    private Wire[] wires;
    private double offset;


	public Parallelepiped(Position pos, double size, double o){
    this.offset = o;    
	this.wires = new Wire[12];
	this.wires[0] = new Wire(pos.relative(size/2, size/this.offset, size/2), pos.relative(-size/2, size/this.offset, size/2));
	this.wires[1] = new Wire(pos.relative(size/2, -size/this.offset, size/2), pos.relative(-size/2, -size/this.offset, size/2));
	this.wires[2] = new Wire(pos.relative(size/2, size/this.offset, size/2), pos.relative(size/2, -size/this.offset, size/2));
	this.wires[3] = new Wire(pos.relative(-size/2, size/this.offset, size/2), pos.relative(-size/2, -size/this.offset, size/2));
	this.wires[4] = new Wire(pos.relative(size/2, size/this.offset, -size/2), pos.relative(-size/2, size/this.offset, -size/2));
	this.wires[5] = new Wire(pos.relative(size/2, -size/this.offset, -size/2), pos.relative(-size/2, -size/this.offset, -size/2));
	this.wires[6] = new Wire(pos.relative(size/2, size/this.offset, -size/2), pos.relative(size/2, -size/this.offset, -size/2));
	this.wires[7] = new Wire(pos.relative(-size/2, size/this.offset, -size/2), pos.relative(-size/2, -size/this.offset, -size/2));  
	this.wires[8] = new Wire(pos.relative(size/2, size/this.offset, size/2), pos.relative(size/2, size/this.offset, -size/2));
	this.wires[9] = new Wire(pos.relative(size/2, -size/this.offset, size/2), pos.relative(size/2, -size/this.offset, -size/2));
	this.wires[10] = new Wire(pos.relative(-size/2, -size/this.offset, size/2), pos.relative(-size/2, -size/this.offset, -size/2));
	this.wires[11] = new Wire(pos.relative(-size/2, size/this.offset, size/2), pos.relative(-size/2, size/this.offset, -size/2));

 
	}

	public Wire[] getWires() {
		return this.wires;
	}
}