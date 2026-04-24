import java.util.ArrayList;
import java.util.*;

class Student implements Comparable{
    int age;
    String name;
    public Student(int age, String name){
        this.age=age;
        this.name=name;
    }
    public String toString(){
        return "Student age:"+age+" "+"Student name:"+name;
    }

    public int compareTo(Student s){
        if(this.age>s.age){
            return 1;
        }
        else{
            return -1;
        }
    }
}
public class Demo {
        public static void main(String[] args) {
         ArrayList<Student> stud=new ArrayList<>();
         stud.add(new Student(12, "UPa"));
         stud.add(new Student(16, "UPa"));
         stud.add(new Student(1, "UPa"));
         stud.add(new Student(10, "UPa"));
         Collections.sort(stud);
         for(Student obj:stud){
            System.out.println(obj);
         }
         
                }}