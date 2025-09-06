package Logics;

public class Pyramid_pattren_16 {
    public static void main(String[] args) {
        for(int i=0;i<5;i++){
            System.out.println();
            for(char j='A';j<'A'+5-i;j++){
                System.out.print(j);
            }
        }
    }
}
