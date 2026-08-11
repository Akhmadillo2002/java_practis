import java.util.Scanner;

public class Task_14 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("a = ");
        int a = scanner.nextInt();

        System.out.print("b = ");
        int b = scanner.nextInt();

        long kopaytma = 1;

        for (int i = a; i <= b; i++) {
            kopaytma *= i;
        }

        System.out.println("Ko'paytma: " + kopaytma);
    }
}
