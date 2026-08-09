import java.util.Scanner;

public class project_3 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("a = ");
        int a = scanner.nextInt();

        System.out.print("b = ");
        int b = scanner.nextInt();

        System.out.print("c = ");
        int c = scanner.nextInt();

        if (a < b && b < c) {
            a = a * 2;
            b = b * 2;
            c = c * 2;
        } else {
            a = -a;
            b = -b;
            c = -c;
        }

        System.out.println("Yangi sonlar:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("c = " + c);
    }
}
