import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // 1. Initialize the fast input pipeline
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        // 2. Read Matrix Dimensions (Rows 'n' and Columns 'm') from the first line
        // Input example: "3 4"
        st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        // 3. Allocate memory for the 2D array
        int[][] mat = new int[n][m];

        // 4. Nested loops to fill the matrix row-by-row
        for (int i = 0; i < n; i++) {
            
            // Read the entire current row line from the console
            st = new StringTokenizer(br.readLine());
            
            for (int j = 0; j < m; j++) {
                // Parse each space-separated integer token into its grid coordinate
                mat[i][j] = Integer.parseInt(st.nextToken());
            }
        }

        // =================================================================
        // 🚀 FAST OUTPUT USING STRINGBUILDER
        // =================================================================
        StringBuilder sb = new StringBuilder();
        sb.append("Your Matrix:\n");
        
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                sb.append(mat[i][j]).append(" ");
            }
            sb.append("\n"); // Move to the next line at the end of each row
        }
        
        // Print the entire constructed string in one single shot
        System.out.print(sb);
    }
}