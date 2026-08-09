import java.util.Scanner;

public class project_13 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("a = ");
        int a = scanner.nextInt();

        System.out.print("b = ");
        int b = scanner.nextInt();

        int product = 1;

        for (int i = a; i <= b; i++) {
            product = product * i;
        }

        System.out.println("Ko'paytma = " + product);
    }
}