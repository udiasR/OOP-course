import java.util.Scanner;



public class p6 {
	public static void main(String []args) {
		Scanner sc = new Scanner(System.in);
		
		String a = sc.next();
		if(palindrome(a)) {
			System.out.println("YES");
		}else {
			System.out.println("NO");
		}
		
		sc.close();
		
	}
	
	public static boolean palindrome(String a) {
		int size = a.length();
		int j = size-1;
		for(int i = 0; i < (size+1)/2;i++) {
			if(a.charAt(i) != a.charAt(j) ) {
				return false;
			}
			j--;
		}
		
		return true;
	}

}
