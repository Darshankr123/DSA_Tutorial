package Logics;

public class Pyramid_Exe_23 {
    public static void main(String[] args) {
        int val = 4;
        for(int i=0;i<4;i++){
            System.out.println();
            for(int j=0;j<=i;j++){
                System.out.print("*");
            }
            for(int j=0;j<=2*5-2*i-1;j++){
                System.out.print(val);
            }
            for(int j=0;j<=i;j++){
                System.out.print("*");
            }
            val--;
        }
    }
}
