import java.util.Scanner;

public class D5 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();

        int aslA = a;
        int aslB = b;

        while (b != 0) {
            int qoldiq = a % b;
            a = b;
            b = qoldiq;
        }

        int ekuk = Math.abs(aslA * aslB) / a;

        System.out.println("EKUK = " + ekuk);
    }
}