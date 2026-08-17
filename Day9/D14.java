import java.util.Scanner;

public class D14 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int sum = 0;

        while (true) {

            int son = scanner.nextInt();

            if (son == 0) {
                break;
            }

            if (son > 0) {
                sum += son;
            }
        }

        System.out.println("Summa = " + sum);
    }
}
