public class localvar {
    public static void main(String[] args){
        // This is a local variable
        int age=21;
        System.out.println("Age is:"+age);
    }
    public static void anotherMethod(){
        // ERROR: 'age' cannot be resolved to a variable here
        //System.out.println(age);
    }
}
