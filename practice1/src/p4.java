import java.util.Scanner;


public class p4 {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		int b = sc.nextInt();
		int c = sc.nextInt();
		sc.close();
		int t= disc(a,b,c);
		if(t == -1) {
			System.out.println("no answer");
		}else {
			int first = (-b + t)/2*a;
			int second = (-b-t)/2*a;
			if(first == second) {
				System.out.print("one solution:" + first);
			}else {
				System.out.println("two solution: " + first + " and " + second);
			}
		}
		
		
	}
	
	public static int disc(int a, int b, int c) {
		int res = b*b-4*a*c;
		if(res < 0) {
			return -1;
		}else {
			return res;
		}
	}
	
}
