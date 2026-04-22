package lab1;
import java.util.Scanner;



public class Analyzer{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Data a = new Data();
		
		
		while(true) {
			System.out.print("Enter number(Q to quit):");
			String input = sc.nextLine();
			try {
				int x = Integer.parseInt(input);
				a.add(x);
				
			}catch(Exception e) {
				if((input.charAt(0) != 'Q') || (input.length() > 1 && input.charAt(0) == 'Q' && input.charAt(1) != ' ')) {
					System.out.println("Invalid input");
				}else break;
			}	
		}
		
		sc.close();
		System.out.println("Average = " + a.avg());
		System.out.println("Maximum = " + a.mx());
	}
	
}
