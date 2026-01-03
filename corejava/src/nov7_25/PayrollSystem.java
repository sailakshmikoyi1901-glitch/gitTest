package nov7_25;

public class PayrollSystem {

	public static void main(String[] args) {
		Employee obj=new Employee();
		obj.setid(12345);
		obj.setname("Sai");
		obj.setsalary(25000.0);
		System.out.println(obj.employeeId+" "+obj.employeeName+" "+obj.salary);
		obj.setsalary(30000.0);
		System.out.println(obj.getsalary());

	}

}
