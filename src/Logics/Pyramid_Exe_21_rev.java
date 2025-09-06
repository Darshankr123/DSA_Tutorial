package Logics;

public class Pyramid_Exe_21_rev {
    public static void main(String[] args) {
        int initSpace = 0;
        for(int i=0;i<5;i++){
            for(int j=0;j<5-i-1;j++){
                System.out.print("*");
            }
            for(int j=0;j<initSpace;j++){
                System.out.print(" ");
            } for(int j=0;j<5-i-1;j++) {
                System.out.print("*");
            }
            initSpace +=2;
            System.out.println();

        }
        initSpace = 8;
        for(int i=0;i<5;i++){
//            System.out.println();
            for(int j=0;j<i;j++){
                System.out.print("*");
            }
            for(int j=0;j<initSpace;j++){
                System.out.print(" ");
            } for(int j=0;j<i;j++) {
                System.out.print("*");
            }
            initSpace -=2;
            System.out.println();
        }
    }
}
