import java.util.Scanner;

public class project_11 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("a = ");
        int a = scanner.nextInt();

        System.out.print("b = ");
        int b = scanner.nextInt();

        int sum = 0;

        for (int i = a + 1; i < b; i++) {
            sum = sum + i;
        }

        System.out.println("Yig'indi = " + sum);
    }
}