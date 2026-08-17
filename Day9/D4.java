import java.util.Scanner;

public class D4 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int count = 0;

        while (true) {

            int son = scanner.nextInt();

            if (son <= 0) {
                break;
            }

            count++;
        }

        System.out.println(count);
    }
}
