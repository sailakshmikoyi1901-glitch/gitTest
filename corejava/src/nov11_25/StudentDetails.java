package nov11_25;

public class StudentDetails {
	public void printDetails(Student s) {
		System.out.println("Student Name:"+s.studentname);
		System.out.println("Marks:"+s.marks);
	}

	public static void main(String[] args) {
		Student obj=new Student();
		StudentDetails obj1=new StudentDetails();
		obj.studentname="Sai";
		obj.marks=92;
		obj1.printDetails(obj);

	}

}
