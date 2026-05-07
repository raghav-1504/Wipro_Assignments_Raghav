package Day5;
class BankAccount{
	private final String accNum;
	private String Name;
	private double balance;
	public BankAccount(String s,String n,double b) {
		this.balance=b;
		this.accNum=s;
		this.Name=n;
	}
	public void setName(String n) {
		this.Name=n;
	}
	
	public String getAccNum(){
		return accNum;
	}
	public String name() {
		return Name;
	}
	public double getBalance() {
		return balance;
	}
	public void deposit(double amt) {
		balance+=amt;
	}
}
public class Bank {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
            BankAccount ba=new BankAccount("ABCD123","Raghav",1500.0);
            ba.setName("Raghav Chekuri");
	        
	}

}
