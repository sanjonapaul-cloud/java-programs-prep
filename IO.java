/* import java.util.Scanner;
public class IO{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter num:");
        int a = sc.nextInt();
        System.out.println("Enter name:");
        String name = sc.nextLine();
        System.out.println(a);
        System.out.println(name);
        sc.close();
    }
} */


/* import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
public class IO {
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader (new InputStreamReader(System.in));
        String a = br.readLine();
        System.out.println(a);
    }
} */

/* import java.io.*;
import java.util.*;
public class IO{
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int a = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());
        System.out.println(a+b);

    }
} */

/* import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
public class IO{
    public static void main(String[] args)throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] arr= br.readLine().split(" ");
        int a = Integer.parseInt(arr[0]);
        int b = Integer.parseInt(arr[1]);
        System.out.println(a+b);

    }
} */

   /*  import java.util.*;
    public class IO {
        public static void main(String[] args){
            StringBuilder sb = new StringBuilder();
            for(int i =1;i<=5;i++){
                sb.append(i).append("\n");
            }
            System.out.println(sb.toString());
        }
    } */
   