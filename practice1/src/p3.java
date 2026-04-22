import java.util.Scanner;

public class p3 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int x = sc.nextInt();
		
		sc.close();
		System.out.println(res(x));
		
		
		
		
		
	}
	
	public static String res(int a) {
		if(a <= 100 && a >= 95) {
			return "A";
		}else if(a < 95 && a >= 90) {
			return "A-";
		}
		else if(a < 90 && a >= 85) {
			return "B+";
		}
		else if(a < 85 && a >= 80) {
			return "B";
		}
		else if(a < 80 && a >= 75) {
			return "B-";
		}
		else if(a < 75 && a >= 70) {
			return "C+";
		}
		else if(a < 70 && a >= 65) {
			return "C";
		}
		else if(a < 65 && a >= 60) {
			return "C-";
		}
		else if(a < 60 && a >= 55) {
			return "D+";
		}
		else if(a < 55 && a >= 50) {
			return "D";
		}else if(a < 50 && a >= 0) {
			return "retake";
		}
		else {
			return "error!";
		}
		
	}

}
