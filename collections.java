import java.util.ArrayList;
class Student{
    int rollNo;
    String name;
    public Student(int rollNo,String name){
        this.rollNo = rollNo;
        this.name = name;
    }
}
public class collections {
    public static void main(String[] args){
        //student arraylist which is dynamic and not fixed unlike arrays
        ArrayList<Student> studentList = new ArrayList<>();
        studentList.add(new Student(101 , "Sanjona"));
        studentList.add(new Student(102 , "Ananya"));
        studentList.add(new Student(103 , "Rahul"));
        //Enhanced for loop for clean code
        for(Student s : studentList){
            //s is an object of the class Student
            System.out.println("Roll No:" + s.rollNo + ", Name:" + s.name);
        }
    }
    
}
