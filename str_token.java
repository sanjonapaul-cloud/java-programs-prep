import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class str_token {
    public static void main(String[] args) throws IOException {
        // 1. Initialize the lightning-fast input stream
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        // 2. Initialize the tokenizer reference variable
        StringTokenizer st;

        // -----------------------------------------------------------------
        // EXAMPLE 1: Reading a single integer (e.g., Number of Test Cases)
        // -----------------------------------------------------------------
        int t = Integer.parseInt(br.readLine().trim());

        // Loop to process multiple test cases
        while (t-- > 0) {
            
            // -----------------------------------------------------------------
            // EXAMPLE 2: Reading a single integer on its own line (e.g., Array Size)
            // -----------------------------------------------------------------
            int n = Integer.parseInt(br.readLine().trim());

            // -----------------------------------------------------------------
            // EXAMPLE 3: Reading a line of space-separated variables
            // -----------------------------------------------------------------
            // Input looks like: 10 20 30
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());

            // -----------------------------------------------------------------
            // EXAMPLE 4: Reading a line of space-separated array elements
            // -----------------------------------------------------------------
            // Input looks like: 5 12 7 9 22
            int[] arr = new int[n];
            st = new StringTokenizer(br.readLine()); // Refresh the tokenizer for the next line
            
            for (int i = 0; i < n; i++) {
                arr[i] = Integer.parseInt(st.nextToken());
            }

            // Your DSA Logic Goes Here (e.g., Solving the problem)
            System.out.println("Processed test case successfully. Array size: " + arr.length);
            System.out.println("Processed test case successfully. Array size: " + a);
            System.out.println("Processed test case successfully. Array size: " + arr[0]);

        }
    }
}
