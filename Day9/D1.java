import java.util.Scanner;

public class D1 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {

            // Bo'sh joylar
            for (int j = 0; j < i; j++) {
                System.out.print("  ");
            }

            // Yulduzchalar
            for (int j = 0; j < n - i; j++) {
                System.out.print("* ");
            }

            System.out.println();
        }
    }
}