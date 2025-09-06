package Logics;

public class Pyramid_Exe_20 {
    public static void main(String[] args) {
        String alphabets[] = {
                "A","B","C","D","E","F","G","H","I","J","K","L","M",
                "N","O","P","Q","R","S","T","U","V","W","X","Y","Z"
        };

        for(int i=1;i<=5;i++){
            System.out.println();
//            char ch = (char) ('A'+i);
            char ch = (char) ('A'+i);
            for(int j=0;j<i;j++){
                System.out.print(alphabets[j+5-i]);
            }
        }
    }
}
