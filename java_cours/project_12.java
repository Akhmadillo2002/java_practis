import java.util.Scanner;

public class project_12 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("n = ");
        int n = scanner.nextInt();

        System.out.print("a = ");
        int a = scanner.nextInt();

        int result = 1;

        for (int i = 1; i <= n; i++) {
            result = result * a;
        }

        System.out.println("Natija = " + result);
    }
}
