import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException; // 1. Must import this!

public class Buff_Read {
    // 2. You MUST add 'throws IOException' to the main method
    public static void main(String[] args) throws IOException { 
        
        // 3. Initialize the reader
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        // 4. Read a line of text
        String input = br.readLine(); 
        
        System.out.println("You typed: " + input);
    }
}

