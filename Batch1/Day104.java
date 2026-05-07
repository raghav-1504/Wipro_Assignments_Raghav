package Batch1;
import java.util.*;
public class Day104 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        Scanner sc = new Scanner(System.in);
        String Product_name=sc.next();
        int price=sc.nextInt();
        int quantity=sc.nextInt();
        boolean available=sc.nextBoolean();
        System.out.println("Product Name: "+Product_name);
        System.out.println("Price: "+price);
        System.out.println("Quantity: "+quantity);
        if(available) {
        	System.out.println("Available: Yes");
            
        }
        else {
        	System.out.println("Available: No");
            
        }
        sc.close();
	}

}
