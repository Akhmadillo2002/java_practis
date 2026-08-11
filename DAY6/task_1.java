import java.util.Scanner;

public class task_1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int kopaytma = 1;

        while (true) {
            System.out.print("Son kiriting: ");
            int son = scanner.nextInt();

            if (son == 0) {
                break;
            }

            kopaytma *= son;
        }

        System.out.println("Ko'paytma: " + kopaytma);
    }
}