import java.util.Scanner;

public class D6 {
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

        int ekub = a;
        int ekuk = Math.abs(aslA * aslB) / ekub;

        System.out.println("EKUB = " + ekub);
        System.out.println("EKUK = " + ekuk);
    }}
