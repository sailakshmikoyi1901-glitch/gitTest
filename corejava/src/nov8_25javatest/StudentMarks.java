package nov8_25javatest;

public class StudentMarks {
	int st1marks;
    int st2marks;
    int st3marks;
    public int avgmarks() {
    	return (st1marks+st2marks+st3marks)/2;
    }
	public static void main(String[] args) {
		StudentMarks obj=new StudentMarks();
		obj.st1marks=80;
		obj.st2marks=90;
		obj.st3marks=85;
		System.out.println(obj.avgmarks());
	}

}
