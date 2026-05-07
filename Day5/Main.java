package Day5;
interface Payment{
	void pay(double amount);
	default void paymentStatus() {
		System.out.println("Success");	}
	
}
class PhonePe implements Payment{
	public void pay(double amount) {
		System.out.println("Paid "+amount+" using PhonePe");
	}
}
class GPay implements Payment{
	public void pay(double amount) {
		System.out.println("Paid "+ amount +" using GPay");
	}
}
public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Payment p1=new PhonePe();
        p1.pay(5000);
        p1.paymentStatus();
        
        Payment p2 = new GPay();
        p2.pay(220);
        p2.paymentStatus();
	}

}
