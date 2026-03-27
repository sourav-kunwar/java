import java.util.Scanner;

public class Operators {
    public static void main(String[] args){

        Scanner scn = new Scanner(System.in);

        int age, experience;
        double salary;

        System.out.print("Enter age: ");
        age = scn.nextInt();

        System.out.print("Enter salary: ");
        salary = scn.nextDouble();

        System.out.print("Enter experience (years): ");
        experience = scn.nextInt();

        // 🔹 Arithmetic
        double bonus = salary * 10 / 100;
        double totalIncome = salary + bonus;

        // 🔹 Assignment
        salary += 5000;

        // 🔹 Comparison
        boolean isAgeValid = age > 21;
        boolean isExpValid = experience >= 2;
        boolean isSalaryValid = salary > 20000;

        // 🔹 Logical
        boolean isEligible = (age > 21 && experience >= 2) || salary > 30000;

        // 🔹 Precedence
        boolean result = age + experience * 2 > 30 && salary / 2 > 10000;

        // 🔹 Output
        System.out.println("\nBonus: " + bonus);
        System.out.println("Updated Salary: " + salary);
        System.out.println("Total Income: " + totalIncome);
        System.out.println("Eligible for Promotion: " + isEligible);
        System.out.println("Final Result: " + result);

        scn.close();
    }
}