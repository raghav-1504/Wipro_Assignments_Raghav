package Day2;
import java.util.*;
public class PasswordRetry {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
        int n=5;
        while(n>=0) {
        		String pass=sc.next();
        		if(pass=="Password@1234")
        		{
        			System.out.println("Login Success");
        		}
        		if(n==0) {
        		System.out.println("Number of attempts limit reached please try again after sometime!");
        		break;}
        	
        	System.out.println("Number of attempts left : "+n);
        	n--;
        }
	}

}
