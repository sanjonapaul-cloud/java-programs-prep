class Student3{
    String name;
    static String college="ABC College";
}
public class Staticvar {
    public static void main(String[] args){
        Student3 s1=new Student3();
        Student3 s2=new Student3();
        Student3 s3=new Student3();
        s1.name="Sanjona";
        s2.name="Riya";
        s3.name="Priti";
        System.out.println(s1.name+"goes to"+s1.college);
        System.out.println(s2.name+"goes to"+s2.college);
        Student3.college="XYZ IIT";
        System.out.println("After update");
        System.out.println(s3.name+"goes to"+s3.college);
        System.out.println(s2.name+"goes to"+s2.college);

    }
}
