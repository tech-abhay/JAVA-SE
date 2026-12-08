package OOPS;
public class lec16Inheritance {
    public static void main(String[] args) {
        EngineeringStudent es = new EngineeringStudent();
        es.markAttendance();// we can inherit from the parent class!
        es.attendLab();

        Student s1 = new Student();
        System.out.println("Leve2");
        s1.markAttendance();
        // s1.attendLab();// we cant inherit from child 
        
        CSEEngineering s2 = new CSEEngineering();
        System.out.println("LEVEL 3");
        s2.attendCseLab();
        s1.markAttendance();
        es.attendLab();
    }
}
//MultiLevel inherit 
////Student
/// engeineering student 
/// CSEEngineering

class Student{
    String name;
    int age;

    void markAttendance(){
        System.out.println("Attendance marked");
    }
}

class EngineeringStudent extends Student{
    void attendLab(){
        System.out.println("Lab Attended");
    }
}
class CSEEngineering extends EngineeringStudent{
    void attendCseLab(){
        System.out.println("Attended CSE LABS!");
    }
}
            //INHERITANCE 
            //(is a ) realtionship 