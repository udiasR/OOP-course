import java.util.Scanner;

public class p2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int x = sc.nextInt();
		
		sc.close();
		
		System.out.println(area(x));
		System.out.println(perimeter(x));
		System.out.println(diagonal(x));
	}
	
	
	public static int area(int a) {
		return a*a;
	}
	
	public static int perimeter(int a) {
		return 4*a;
	}
	
	public static double diagonal(int a) {
		int c = 2*a*a;
		return Math.sqrt(c);
	}

}
