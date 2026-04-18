import java.util.Scanner;

public class AddOrMultiply {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        
        System.out.print("Enter choice (1 for Addition, 2 for Multiplication): ");
        int choice = sc.nextInt();

        
        if (choice == 1) {
            double sum = num1 + num2;
            System.out.println("Result (Addition): " + sum);
        } else if (choice == 2) {
            double product = num1 * num2;
            System.out.println("Result (Multiplication): " + product);
        } else {
            System.out.println("Invalid choice!");
        }

        sc.close();
    }
}