package Day11;
import java.io.*;
public class Io_Examp {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
      FileWriter fw = new FileWriter("Raghav.txt");
      fw.write("Hi! I am Raghav");
      
      fw.write("\nThis is an example of reading a file");
      fw.write("\nHello! World");
      fw.close();
      
      FileReader fr=new FileReader("Raghav.txt");
      System.out.println(fr.readAllLines());
    		  }

}
