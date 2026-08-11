import java.util.Scanner;

public class Task_13 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("N = ");
        int n = scanner.nextInt();

        for (int i = 0; i <= n; i++) {
            System.out.println(i + " -> " + Math.sqrt(i));
        }
    }
}
