package Logics;

public class Pyramid_Exe_22 {
    public static void main(String[] args) {
//        int stars = 1;
        for(int i=0;i<5;i++){
            System.out.println();
            for(int j=0;j<i;j++){
                System.out.print("*");
            }
            for(int j=0;j<2*5-2*i+1;j++){
                System.out.print(" ");
            }
            for(int j=0;j<i;j++){
                System.out.print("*");
            }
        }
        for(int i=0;i<5;i++){
            System.out.println();
            for(int j=0;j<5-i;j++){
                System.out.print("*");
            }
            for(int j=0;j<2*i+1;j++){
                System.out.print(" ");
            }
            for(int j=0;j<5-i;j++){
                System.out.print("*");
            }
        }
    }
}
