package nov18_25;

public class LargestNumber {
	public void Number(int a, int b, int c) {
		if(a>b) {
			System.out.println(a+" is largest");
		}  
		  if(b>c) {
			System.out.println(b+" is largest");
		} 
		  else{
			System.out.println(c+" is largest");
		}
	}

	public static void main(String[] args) {
		LargestNumber obj=new LargestNumber();
		obj.Number(30, 36, 20);

	}

}
