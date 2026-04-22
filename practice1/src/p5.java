import java.util.Scanner;


public class p5 {
	public static void main(String []args) {
		Scanner sc  = new Scanner(System.in);
		
		double balance = sc.nextDouble();
		double interest = sc.nextDouble();
		sc.close();
		
		System.out.println(res(balance, interest)+balance);
		
	}

	public static double res(double a, double x) {
		return (a*x)/100;
	}
}
