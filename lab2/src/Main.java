import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] withdrawals = new double[7];

        System.out.println("Enter withdrawal amounts for 7 days:");

        for (int i = 0; i < 7; i++) {
            System.out.print("Day " + (i + 1) + " withdrawal: ");
            withdrawals[i] = scanner.nextDouble();
        }

        int countSmall = 0;
        for (double amount : withdrawals) {
            if (amount < 1000) {
                countSmall++;
            }
        }

        if (countSmall > 3) {
            System.out.println("Unusual Activity Detected (" + countSmall + " small withdrawals)");
        } else {
            System.out.println("Normal Transaction Pattern");
        }

        scanner.close();
    }
}
