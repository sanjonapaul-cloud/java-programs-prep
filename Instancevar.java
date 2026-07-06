class Student{
    // Instance variable: Each student object gets its own unique copy
    int marks;
}
public class Instancevar {
    public static void main(String[] args){
        Student s1=new Student();
        Student s2=new Student();
        s1.marks=85;
        s2.marks=92;
        System.out.println("STUDENT 1:"+s1.marks);
        System.out.println("STUDENT 2 :"+s2.marks);
    }
    
}
