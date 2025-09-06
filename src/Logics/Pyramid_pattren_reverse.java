package Logics;
//
//public class Pyramid_pattren_reverse {
//    public static void main(String[] args) {
//        for(int i=0;i<5;i++){
//            for(int j=0;j<i;j++){
//                System.out.print(" ");
//            }for(int j=0;j<2*5-(2*i+1);j++){
//                System.out.print("*");
//            }for(int j=0;j<i;j++){
//                System.out.print(" ");
//            }
//            System.out.println();
//        }
//    }
//}

class PyramidRevers{
    public static void main(String[] args) {
        for(int i=0;i<5;i++){
            System.out.println();
            for(int j=0;j<i;j++){
                System.out.print(" ");
            }for(int j=0;j<2*5-2*i-1;j++){
                System.out.print("*");
            }
        }
    }
}