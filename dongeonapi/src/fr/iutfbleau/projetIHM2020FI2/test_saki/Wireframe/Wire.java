public class Wire{
private Position start;

private Position end;

Wire(Position s, Position e){

this.start = s;

this.end = e;

}

Position getStart() {
	return this.start;
}

Position getEnd() {
	return this.end;
}

}