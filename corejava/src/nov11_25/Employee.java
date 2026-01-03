package nov11_25;

public class Employee {
	double updatedsalary=50000.0;
	public void increaseSalary(Employee e) {
		e.updatedsalary=e.updatedsalary+(e.updatedsalary*0.10);
		System.out.println("Updated Salary of Teja is:"+e.updatedsalary);
	}
public static void main(String [] args) {
	Employee obj=new Employee();
	obj.updatedsalary=50000.0;
	obj.increaseSalary(obj);
}
}
