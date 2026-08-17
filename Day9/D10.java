import java.util.Scanner;

public class D10 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        for (int son = 2; son <= n; son++) {

            boolean tub = true;

            for (int i = 2; i < son; i++) {

                if (son % i == 0) {
                    tub = false;
                    break;
                }
            }

            if (tub) {
                System.out.print(son + " ");
            }
        }
    }
}
