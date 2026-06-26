import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class str_build {
    public static void main(String[] args) throws IOException {
        // Fast Input Setup
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        
        int[] arr = new int[n];
        StringTokenizer st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        // =================================================================
        // 🚀 THE STRINGBUILDER TEMPLATE STARTS HERE
        // =================================================================
        
        // 1. Initialize the mutable character buffer
        StringBuilder sb = new StringBuilder();

        // Pattern A: Appending elements separated by spaces (e.g., Printing an Array)
        for (int i = 0; i < n; i++) {
            sb.append(arr[i]).append(" "); 
        }
        
        // Move to a new line in the buffer for the next set of outputs
        sb.append("\n"); 

        // Pattern B: Appending text strings and characters
        String message = "Result calculated:";
        sb.append(message).append("\n");

        // Pattern C: Appending data inside a conditional grid (e.g., Matrix / 2D Array)
        int[][] matrix = {{1, 2}, {3, 4}};
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                sb.append(matrix[i][j]).append(" ");
            }
            sb.append("\n"); // Newline at the end of each row
        }

        // 2. Flash the entire accumulated buffer to the console in ONE single shot
        System.out.print(sb);
    }
} 
