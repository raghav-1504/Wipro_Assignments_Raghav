package Day11;
import java.io.*;

public class Buffer_Examp {
    public static void main(String[] args) throws IOException {
            BufferedWriter bw = new BufferedWriter(new FileWriter("Example.txt"));
            bw.write("Hi Everyone!");
            bw.close();
            BufferedReader br = new BufferedReader(new FileReader("Example.txt"));
                System.out.println(br.readLine());
                br.close();        
        }
    }
