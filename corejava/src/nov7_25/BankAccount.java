package nov7_25;

public class BankAccount {
	long accountNumber;
	String accountHolderName;
	double balance;
	public long getNumber() {
		return accountNumber;
	}
	public String getName() {
		return accountHolderName;
	}
	public double getbalance() {
		return balance;
	}
	public void setnumber(long accountnumber) {
		accountNumber=accountnumber;
	}
	public void setname(String accountholdername) {
		accountHolderName=accountholdername;
	}
	public void setbalance(double Balance) {
		balance=Balance;
	}
	public String printDetails() {
		return "accountNumber:"+accountNumber+" "+" accountHolderName:"+ accountHolderName+" "+"balance:"+ balance;
	}

}
