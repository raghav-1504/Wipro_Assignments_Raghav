package Day2;

public class WithdrawalSystem {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
           int balance=10000;
           int withdrawal_amt=5000;
           if(withdrawal_amt<=balance) {
        	   System.out.println("Withdrawal Successful");
           }
           else {
        	   System.out.println("Insufficient Balance");
           }
	}

}
