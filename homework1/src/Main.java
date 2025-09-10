import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String fullName = "Maryam Rasheed";
        int age = 22;
        float heightInFeet = 5.3f;
        boolean isMorningStudent = true;

        float heightInCm = heightInFeet * 30.48f;
        System.out.printf("Name: %s | Age: %d | Height: %.2f cm | Morning: %b", fullName, age, heightInCm, isMorningStudent);

        /*TASK 2*/
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int number = sc.nextInt();

        if (number == 0){
            System.out.println("The number is zero");
        } else {
            if (number >0) {
                if (number % 2 == 0) {
                    System.out.println("The number is positive and even");
                } else {
                    System.out.println("The number is positive and odd");
                }
            } else {
                if (number % 2==0) {
                    System.out.println("The number is negative and even");
                } else {
                    System.out.println("The number is negative and odd");
                }
            }
        }
    /* Task3 */
        System.out.print("Enter item price: ");
        double itemPrice = sc.nextDouble();

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        double total = itemPrice * quantity;
        double discount;
        double finalAmount;

        if (total > 1000) {
            discount = total * 0.20;
        } else {
            if (total > 500) {
                discount = total * 0.10;
            } else {
                discount = total * 0.05;
            }
        }
        finalAmount = total - discount;
        System.out.printf("Total Price: %.2f%n", total);
        System.out.printf("Discount: %.2f%n", discount);
        System.out.printf("Final Payable Amount: %.2f%n", finalAmount);

        // --- Task 4
        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        // --- Task 5
        System.out.print("Enter a positive integer: ");
        int num = sc.nextInt();

        int sum = 0;
        int evenCount = 0;
        int oddCount = 0;

        while (num > 0) {
            int digit = num % 10;
            sum += digit;

            if (digit % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }

            num = num / 10;
        }

        System.out.println("Sum = " + sum);
        System.out.println("Even digits = " + evenCount);
        System.out.println("Odd digits = " + oddCount);
    }
}