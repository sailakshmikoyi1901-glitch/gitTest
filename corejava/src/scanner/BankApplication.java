package scanner;

public class BankApplication {
	private String customerName;
	private String customerAddress;
	private long phoneNumber;
	private double balance;
	
	public BankApplication(String customerName, String customerAddress, long phoneNumber, double balance) {
		this.customerName=customerName;
		this.customerAddress=customerAddress;
		this.phoneNumber=phoneNumber;
		this.balance=balance;
		System.out.println("Account Created Successfully");
		
	}
	public void deposit(double amount) {
		if(amount<=0) {
			System.out.println("Invalid account balance");
		}
		else {
			this.balance += amount;
			System.out.println("updated amount :" + this.balance);
		}
	}
	public void withdraw(double amount) {
		if(amount<=0) {
			System.out.println("Invalid withdrawal amount");
			
		}else if(amount>balance) {
			System.out.println("Insufficient funds");
			this.balance -= amount;
			
		}else {
			
			System.out.println("withdrawal is successful:" + this.balance);
		}
		
	}
	public void showBalance() {
		System.out.println("current balance:"+ this.balance);
		
	}
	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public String getCustomerAddress() {
		return customerAddress;
	}

	public void setCustomerAddress(String customerAddress) {
		this.customerAddress = customerAddress;
	}

	public long getPhoneNumber() {
		return phoneNumber;
	}

	public void setPhoneNumber(long phoneNumber) {
		this.phoneNumber = phoneNumber;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}
	

}
