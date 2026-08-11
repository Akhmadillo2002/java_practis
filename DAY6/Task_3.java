import java.util.Scanner;

public class Task_3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("a = ");
        int a = scanner.nextInt();

        System.out.print("b = ");
        int b = scanner.nextInt();

        int count = 0;

        for (int i = a; i <= b; i++) {
            System.out.print(i + " ");
            count++;
        }

        System.out.println("\nSonlar soni: " + count);
    }
}
