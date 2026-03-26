import java.util.Scanner;

public class Area {
    public static void main(String[] args) {
        int len;
        int bre;
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter length of the rectangle: ");
        len = scn.nextInt();
        System.out.print("\nEnter breath of the rectangle:");
        bre = scn.nextInt();

        int area;
        area = len * bre;
        System.out.println("Area of the rectangle with: \n" + "length:" + len + "\nbreath" + bre +"\nis = " + area);
    }
}
