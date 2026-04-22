package practice2;
import java.util.Scanner;


public class StarTriangle {
	int x;
	
	public StarTriangle(int x) {
		this.x = x;
	}
	
	public String toString() {
		String s = "";
		for(int j = 1; j <= x;j++) {
			for(int k = 0; k < j;k++) {
				s = s+"[*]";
			}
			s+='\n';
		}
		
		return s;
		
		
	}
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int a = sc.nextInt();
		sc.close();
		StarTriangle small = new StarTriangle(a);
		System.out.println(small);
		

	}

}
