package Logics;

public class Pyramid_Exe_11 {
    public static void main(String[] args) {
        for(int i=0;i<5;i++){
            System.out.println();
            for(int j=0;j<=i;j++){
                if(i%2==0 || i%3 == 0 ){
                    System.out.print("1");
//                    i=i-1;
                }else{
                    System.out.print("0");
                }
            }
        }
    }
}
