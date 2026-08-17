import java.util.Scanner;

public class D8 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();

        for (int i = a + 1; i < b; i++) {

            for (int j = 0; j < i; j++) {
                System.out.print(i);
            }
        }
    }
}
