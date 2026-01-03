package switchCase;

public class Gender {
	public void getGender(String gender) {
		switch(gender) {
		case "female":
			System.out.println("Gender is Female");
			break;
		case "male":	
			System.out.println("Gender is male");
			break;
		default:	
			System.out.println("Others");
		
		}
	}

	public static void main(String[] args) {
		Gender obj=new Gender();
		obj.getGender("female");

	}

}
