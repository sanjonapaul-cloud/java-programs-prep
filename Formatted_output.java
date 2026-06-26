/*public class Formatted_output {
    public static void main(String[] args){
        int x=10;
        System.out.printf("Value = %d",x);
    }
}*/

public class Formatted_output {
    public static void main(String[] args){
        String name="Alex";
        int age=20;
        double gpa=4.18;
        System.out.printf("Student name is %s , his age is %d , his gpa is %f.",name,age,gpa);
        gpa=4.65;
        System.out.printf("%f",gpa);   
        double pi=3.1426784596;
        System.out.printf("2 decimal digits = %.2f%n",pi);
        System.out.printf("2 decimal digits = %.4f%n",pi);
        int id1 = 5;
        int id2 = 124;
        int id3 = 9843;

        // %5d means "allocate at least 5 spaces for this integer, right-aligned"
        System.out.printf("ID: %5d%n", id1);
        System.out.printf("ID: %-5d%n", id1);
        System.out.printf("ID: %5d%n", id2);
        System.out.printf("ID: %5d%n", id3);
        int hours = 9;
        int minutes = 5;

        // %02d means "allocate 2 spaces, and pad with zeros if empty"
        System.out.printf("The time is %02d:%02d%n", hours, minutes);
    }
}