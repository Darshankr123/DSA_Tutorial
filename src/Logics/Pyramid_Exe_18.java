package Logics;

public class Pyramid_Exe_18 {
    public static void main(String[] args) {
        for (int i = 0; i < 5; i++) {
            System.out.println();
            for (int j = 0; j < 5 - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j < 2 * i + 1;) {
                if(j<=(2 * i+1)/2){
                    j++;
                }else{
                    j--;
                }
                System.out.print(j);
            }
            for (int j = 0; j < 5 - i; j++) {
                System.out.print(" ");
            }
        }

    }
}
