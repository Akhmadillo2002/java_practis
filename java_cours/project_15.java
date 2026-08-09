import java.util.Scanner;

public class project_15 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("n = ");
        int n = scanner.nextInt();

        int power = 1;

        while (power < n) {
            power = power * 3;
        }

        if (power == n) {
            System.out.println("3 ning darajasi");
        } else {
            System.out.println("3 ning darajasi emas");
        }
    }
}