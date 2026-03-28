import java.util.Scanner;

public class Max {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        int a = scn.nextInt();
        int b = scn.nextInt();
        int c = scn.nextInt();

        //finding the max number

//        int max = a;
//        if(b > max){
//            max = b;
//        }
//        if(c > max){
//            max = c;
//        }
//        System.out.println(max);
    // using method
        int max = Math.max(c,Math.max(a,b));
        System.out.println("Maxi is: " + max);
    }
}
