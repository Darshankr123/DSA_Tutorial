package collections;

import java.lang.reflect.Array;
import java.util.ArrayList;

class GenricStudent{
    void print(){
        System.out.println("GenricStudent");
    }
}

class GEnggStudent extends GenricStudent{
    void print(){
        System.out.println("EnggStudent");
    }
}

class GManagementStudent extends GenricStudent{
    void print(){
        System.out.println("GManagementStudent");
    }
}

public class WildCardInGenerics {

    static void printStudent(ArrayList<? extends GenricStudent> al){
        for(GenricStudent s:al){
//            System.out.println(s.print());
            s.print();
        }
    }
    public static void main(String[] args) {
        ArrayList<GenricStudent> al1 = new ArrayList<>();
        al1.add(new GEnggStudent());
        printStudent(al1);
        ArrayList<GenricStudent> al2 = new ArrayList<>();
        al2.add(new GManagementStudent());
        printStudent(al2);
    }
}
