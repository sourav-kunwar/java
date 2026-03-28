import java.util.Scanner;

public class Fibo {
    public static void main(String[] args) {
        int n;
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter the Nth number in fibonacci number:");
        n = scn.nextInt();
        int a = 0;
        int b = 1;
        int count = 2;
        while (count <= n){
            int temp = b;
            b = b + a;
            a = temp;
            count++;
        }
        System.out.println(b);
    }
}
