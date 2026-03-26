import java.util.Scanner;

public class Input {
    public static void main(String[] args){
        Scanner scn = new Scanner(System.in);
        int id = scn.nextInt();
        System.out.println("id = " + id);
        String name = scn.next();
        System.out.println("name : " + name);
    }
}
