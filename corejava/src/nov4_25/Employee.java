package nov4_25;

public class Employee {
	String employeeName;
	int employeeId;
	double employeeSalary;
	public void addEmployeeDetails(String empName, int empId, double empSalary) {
		employeeName=empName;
		employeeId=empId;
		employeeSalary=empSalary;
	}
	public String displayDetails() {
		return employeeName+" "+employeeId+" "+employeeSalary;
	}
	public static void main(String[] args) {
		Employee obj=new Employee();
		
		obj.employeeName="sai lakshmi";
		obj.employeeId=20;
		obj.employeeSalary=50000.0;
		System.out.println(obj.displayDetails());
		
	}

}
