package p4;

import java.util.Date;
import java.util.Vector;

public class Manager extends Employee{
	
	public double bonus;
	
	public Vector<Employee>Employees = new Vector<Employee>();

	Manager(String name, double salary, Date hireDate, String insuranceNumber, double bonus) {
		super(name, salary, hireDate, insuranceNumber);
		this.bonus = bonus;
		// TODO Auto-generated constructor stub
	}
	
	
	public String toString() {
		return super.toString()+"  "+Employees;
	}
	
	public boolean equals(Object o) {
		if(o == this)return true;
		
		if(!(o instanceof Manager))return false;
		
		Manager x = (Manager) o;
		
		return super.equals(x) && this.Employees.equals(x.Employees) && this.bonus == x.bonus;
	}
	
	
	public Object clone() throws CloneNotSupportedException {
		Manager cloned = (Manager) super.clone();
		cloned.Employees = new Vector<Employee>(); 
		
		for(Employee x : this.Employees) {
			cloned.Employees.add((Employee) x.clone());
		}
		
		return cloned;
	}
	
	
	public int compareTo(Employee xs) {
		Manager j = (Manager) xs;
		int x = Double.compare(j.getSalary(), this.getSalary());
		
		if(x == 0) {
			return Double.compare(this.bonus, j.bonus);
		}
		return x;
	}

}
