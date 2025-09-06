package Logics;

public class Pyramid_Exe_10 {
    public static void main(String[] args) {
        for(int i=0;i<10;i++){
            System.out.println();
            if(i<5){
                for(int j=0;j<i;j++){
                    System.out.print("*");
                }
            }else{
                for(int j=0;j<10-i;j++){
                    System.out.print("*");
                }
            }

        }
    }
}
