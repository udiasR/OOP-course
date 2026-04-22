package p1A;

public class Main {

	public static void main(String[] args) {
//		Shape3D a = new Shape3D();    it will show error;
		
		Shape3D a = new Cylinder(1,2);
		
		Shape3D b = new Sphere(1);
		
		Shape3D c = new Cube(3);
		
		System.out.println("Volume: "+ a.volume());
		System.out.println("Surface Area: "+ a.surfaceArea());
		
		
		System.out.println("Volume: "+ b.volume());
		System.out.println("Surface Area: "+ b.surfaceArea());
		
		
		System.out.println("Volume: "+ c.volume());
		System.out.println("Surface Area: "+ c.surfaceArea());

	}

}
