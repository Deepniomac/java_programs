// Write a Java program to implement tries, catch, finally blocks.
import java.util.Scanner;
class ExceptionHandling {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        try {
            int num = sc.nextInt();
            System.out.println("You entered: " + num);
        } catch (Exception e) {
            System.out.println("Invalid input! Please enter a valid integer.");
        } finally {
            sc.close();
            System.out.println("Scanner closed.");
        }
    }
}
