package nov7_25;

public class BankApplication {

	public static void main(String[] args) {
		BankAccount obj=new BankAccount();
		obj.accountNumber=123456789;
		obj.accountHolderName="Sai";
		obj.balance=1000.0;
		System.out.println(obj.printDetails());
		obj.balance=2000.0;
		System.out.println(obj.balance);
	}
}
