import java.util.Scanner;

public class D3 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();

        while (b != 0) {
            int qoldiq = a % b;
            a = b;
            b = qoldiq;
        }

        System.out.println("EKUB = " + a);
    }
}