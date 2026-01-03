package whileloop;

public class Neon {
	public boolean getNeon(int num) {
		int square=num*num;
		int temp=num;
		int sum=0;
		while(square!=0) {
			int rem= square%10;
			sum=sum+rem;
			square/=10;
		}
		return sum==temp;
	}
	public static void main(String[] args) {
		Neon a=new Neon();
		System.out.println(a.getNeon(9)?"Neon":"! Neon");
		for(int i=1; i<10; i++) {
			boolean result =new Neon().getNeon(i);
			if(result) {
				System.out.println(i);
			}
		}
	}
}
