package fr.iutfbleau.projetIHM2020FI2.test_Costa;

public class Wire{
private Position start;

private Position end;

Wire(Position s, Position e){

this.start = s;

this.end = e;

}

public Position getStart() {
	return this.start;
}

public Position getEnd() {
	return this.end;
}

public void setStart(Position s) {
	this.start = s;

}

public void setEnd(Position e) {
	this.end = e;

}

}