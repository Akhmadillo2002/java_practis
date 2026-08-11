import java.util.Scanner;

public class task_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("a = ");
        int a = scanner.nextInt();

        System.out.print("b = ");
        int b = scanner.nextInt();

        for (int i = a + 1; i < b; i++) {
            if (i % 4 == 0) {
                System.out.print(i + " ");
            }
        }
    }
}