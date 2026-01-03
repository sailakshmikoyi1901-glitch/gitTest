package nov14_25;

public class Employee {
	int empid;
	String empName;
	double empSalary;
	public int getid() {
		return empid;
	}
	public String getname() {
		return empName;
	}
	public double getsalary() {
		return empSalary;
	}
	public void setid(int empId) {
		empid=empId;
	}
	public void setname(String empname) {
		empName=empname;
	}
	public void setsalary(double empsalary) {
		empSalary=empsalary;
	}
	public static Employee getEmployeeDetails(int empid, String empName, double empSalary) {
		Employee obj1=new Employee();
		obj1.setid(empid);
		obj1.setname(empName);
		obj1.setsalary(empSalary);
		return obj1;

	}

}
