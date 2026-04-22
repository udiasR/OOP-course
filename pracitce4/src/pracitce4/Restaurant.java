package pracitce4;

public class Restaurant {
	String name;

    Restaurant(String name) {
        this.name = name;
    }

	boolean servePizza(CanHavePizza eater){
		eater.eatPizza();
        if(eater instanceof Person) {
			// process payments 
       
        	if(((Person) eater).getBalance() < 10) {
        		System.out.println("not sufficient balance there");
        	}else {
        		((Person) eater).takeFromBalance(10);
        		System.out.println("everything is cool!!!");
        	}
        }else {
        	System.out.println("Payment is not needed, because ANIMAL");
        }
        return true;
	}

}
