import java.util.Scanner;

public class task3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter number of rows: ");
        int n = scanner.nextInt();
        for (int row = 0; row < n; row++) {

            for (int space = 0; space < n - row - 1; space++) {
                System.out.print("  ");
            }
            int value = 1;
            for (int col = 0; col <= row; col++) {
                System.out.print(value + "   ");
                value = value * (row - col) / (col + 1);
            }
            System.out.println();
        }
        scanner.close();
    }
}
