package nov17_25;

public class Vote {
	public boolean canVote(int age) {
		if(age>=18) {
			return true;
		}
		return false;
	}

	public static void main(String[] args) {
		Vote obj=new Vote();
		System.out.println("Can vote (Age 20)? " +obj.canVote(20));

	}

}
