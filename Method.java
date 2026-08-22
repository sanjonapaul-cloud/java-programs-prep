import java.util.Scanner;
public class Method {
    static void sum(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter first Number:");
        int num1=sc.nextInt();
        System.out.println("Enter the second number:");
        int num2=sc.nextInt();
        int sum = num1 + num2;
        System.out.println("The sum is ="+sum);
    }
    public static void main(String[] args){
          sum();
    }
}