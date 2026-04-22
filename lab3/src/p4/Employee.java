package p4;
import java.util.Date;


public class Employee extends Person implements Cloneable, Comparable<Employee>{
	private double salary;
	private Date hireDate;
	private String insuranceNumber;
	
	public Employee(String name, double salary, Date hireDate, String insuranceNumber){
		super(name);
		this.salary =salary;
		this.hireDate = hireDate;
		this.insuranceNumber = insuranceNumber;
	}
	
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public Date getHireDate() {
		return hireDate;
	}
	public void setHireDate(Date hireDate) {
		this.hireDate = hireDate;
	}
	public String getInsuranceNumber() {
		return insuranceNumber;
	}
	public void setInsuranceNumber(String insuranceNumber) {
		this.insuranceNumber = insuranceNumber;
	}
	
	
	
	public String toString() {
		return super.toString() +  " has a salary: " + this.salary + 
				" from " + this.hireDate;
	}
	
	public boolean equals(Object o) {
		if(o == this)return true;
		
		if(!(o instanceof Employee))return false;
		
		Employee p =  (Employee) o;
		return p.hireDate.equals(this.hireDate) &&
				p.insuranceNumber.equals(this.insuranceNumber) &&
				p.salary == this.salary &&
				p.getName().equals(this.getName());
	}
	
	@Override
	public Object clone() throws CloneNotSupportedException {
		Employee cloned = (Employee) super.clone();
		cloned.hireDate = (Date) hireDate.clone(); // because, object reference, other fields are primitive;
		return cloned;
	}
	
	public int compareTo(Employee s) { // descending
		Employee x = (Employee)s;
		if(this.salary > x.salary) return -1; // this comes before x
		if(this.salary < x.salary) return 1;  // this comes after x
		return 0;
	}
	
}
