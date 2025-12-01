package nov19_25;

public class LoanApproval {
	public String checkLoanApproval(double salary, int creditscore) {
		if (salary>=80000 && creditscore>=750) {
			return "Loan Approved Immediately";
		}else if (salary>=50000 && salary<=80000 && creditscore>=650 && creditscore<=750) {
			return "Loan Approved with Higher Interest Rate";
		}else if (salary>=30000 && salary<=50000 && creditscore>=500 && creditscore<=650) {
			return "Co-signer Required";
		}
		return "Loan Rejected";
	}

	public static void main(String[] args) {
		LoanApproval obj=new LoanApproval();
		System.out.println(obj.checkLoanApproval(60000, 650));

	}

}
