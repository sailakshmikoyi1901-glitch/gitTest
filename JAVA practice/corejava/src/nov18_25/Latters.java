package nov18_25;

public class Latters {
	public String checkLatters(String latter) {
		if(latter=="a"||latter=="e"||latter=="i"||latter=="o"||latter=="u") {
			return "vowel";
		}else {
			return "consonant";
		}
	}

	public static void main(String[] args) {
		Latters obj=new Latters();
		System.out.println(obj.checkLatters("b"));

	}

}
