import java.util.Scanner;

public class java {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Son kiriting (1-999): ");
        int n = scanner.nextInt();

        if (n >= 1 && n <= 9) {
            if (n % 2 == 0)
                System.out.println("Bir xonali juft son");
            else
                System.out.println("Bir xonali toq son");

        } else if (n >= 10 && n <= 99) {
            if (n % 2 == 0)
                System.out.println("Ikki xonali juft son");
            else
                System.out.println("Ikki xonali toq son");

        } else if (n >= 100 && n <= 999) {
            if (n % 2 == 0)
                System.out.println("Uch xonali juft son");
            else
                System.out.println("Uch xonali toq son");

        } else {
            System.out.println("Son 1-999 oralig'ida bo'lishi kerak!");
        }
    }
}
