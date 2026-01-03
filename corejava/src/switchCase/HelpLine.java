package switchCase;

public class HelpLine {
	public void helplineNumber(int num) {
		switch(num) {
		case 100:
			System.out.println("Police");
			break;
		case 101:
			System.out.println("Fire");
			break;
		case 102:
			System.out.println("Ambulance");
			break;
		case 103:
			System.out.println("Traffic Police");
			break;
		case 104:
			System.out.println("State level Helpline for health");
			break;
		case 108:
			System.out.println("Diasster Managment / medical helpline");
			break;
		default:
			System.out.println("There is no services on this number");
		}
	}

	public static void main(String[] args) {
		HelpLine obj = new HelpLine();
		obj.helplineNumber(106);

	}

}
