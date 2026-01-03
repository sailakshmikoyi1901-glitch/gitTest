package nov5_25;

public class Example {
	String empname;
	String empdesg;
	long empsalary;
	int empid;
	public String gatName() {
		return empname;
	}
	public void setName(String name) {
		empname=name;
	}
	public String gatDesg() {
		return empdesg;
	}
	public void setDesg(String desg) {
		empdesg=desg;
	}
	public long gatSalary() {
		return empsalary;
	}
	public void setSalary(long salary) {
		empsalary=salary;
	}
	public int gatId() {
		return empid;
	}
	public void setId(int id) {
		empid=id;
	}

	public static void main(String[] args) {
		Example obj=new Example();
		obj.setName("sai");
		obj.setDesg("SD");
		obj.setId(1234);
		obj.setSalary(100000);
		System.out.println(obj.gatName());
		System.out.println(obj.gatDesg());
		System.out.println(obj.gatId());
		System.out.println(obj.gatSalary());

	}

}
