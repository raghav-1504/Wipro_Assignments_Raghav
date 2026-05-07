package Day3;

public class BankAccount {
         private int balance;
         public void setBalance(int balance) {
        	 this.balance=balance;
         }
         public int getBalance() {
        	 return balance;
         }

         public void deposit(int amount) {
        	 if(amount>0) {
        		 balance+=amount;
        	 }
         }
         public void withdrawal(int amount) {
        	 if(amount>0 && amount <= balance) {
        		 balance-=amount;
        	 }
        	 else {
        		 System.out.println("Insufficient Balance");
        	 }
         }
	public static void main(String[] args) {
		// TODO Auto-generated method stub
         BankAccount b= new BankAccount();
         b.setBalance(100000);
         b.deposit(1000);
         b.withdrawal(500);
         System.out.println(b.getBalance());
	}

}
