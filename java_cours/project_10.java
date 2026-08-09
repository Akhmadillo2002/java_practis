import java.util.Scanner;

public class project_10 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("a = ");
        int a = scanner.nextInt();

        System.out.print("b = ");
        int b = scanner.nextInt();

        for (int i = 1; i <= b; i++) {
            System.out.print(a);
        }
    }
}
