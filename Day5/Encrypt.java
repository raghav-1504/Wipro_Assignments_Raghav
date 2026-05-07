package Day5;
final class SecurityModule{
	public void encryptData(String s) {
		System.out.println("Encrypting Data..."+s);
	}
	public void decryptData(String s) {
		System.out.println("Decrypting Data :"+s);
	}
}
public class Encrypt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
           SecurityModule sm=new SecurityModule();
           sm.encryptData("I am Raghav");
           sm.decryptData("Encrypted Data");
	}

}
