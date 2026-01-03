package nov14_25;

public class Company {

	public static void main(String[] args) {
		Employee obj=Employee.getEmployeeDetails(2345, "sai",20000.0);
		System.out.println(obj.getid());
		System.out.println(obj.getname());
		System.out.println(obj.getsalary());

	}

}
