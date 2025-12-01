package staticmethods;

public class EmployeeSalaryUpdate {
	static int basic=20000;
	static int bonus=5000;
	public static void calculateSalary() {
		int add=basic+bonus;
		System.out.println(add);
	}

	public static void main(String[] args) {
		calculateSalary();

	}

}
