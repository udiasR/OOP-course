package p1A;

public class Cube extends Shape3D{
	private double size;
	Cube(double size){
		this.size = size;
	}
	@Override
	public double volume() {
		return Math.pow(size, 3);
	}
	@Override
	public double surfaceArea() {
		return 6 * size * size;
	}

}
