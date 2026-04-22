
public class Hello_World {

	public static void main(String[] args) {
		firstlast();
		secondLn();
		firstlast();
	}
	
	
	public static void firstlast() {
		System.out.print("+");
		for(int i = 0; i < 4;i++) {
			System.out.print('-');
		}
		System.out.println('+');
		
	}
	
	public static void secondLn() {
		System.out.print('|');
		System.out.print("dias");
		System.out.println('|');
	}
	
	
	
	

}
