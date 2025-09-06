package Logics;

public class Pyramid_Exe_16 {
    public static void main(String[] args) {
        for(char i=0;i<=5;i++){
            System.out.println();
            char ch = (char) ('A'+i);
            for(char j=0;j<=i;j++){
                System.out.print(ch);
            }
        }
    }
}
