package collections;

import java.util.ArrayList;

class Student{}

class EnggStudent extends Student{}

class Test{
    public static void main(String[] args) {
        ArrayList<? extends Student>  s1 = new ArrayList<Student>();
        ArrayList<EnggStudent> s2 = new ArrayList<EnggStudent>();

        System.out.println(s1==s2);
//        Student s1 = new Student();
//        EnggStudent s2 = new EnggStudent();
//        System.out.println(s1==s2);
    }
}
