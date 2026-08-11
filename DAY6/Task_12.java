import java.util.Scanner;

public class Task_12 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("1 kg konfet narxi: ");
        double narx = scanner.nextDouble();

        for (double kg = 1.1; kg <= 2.0; kg += 0.1) {
            System.out.println(kg + " kg = " + (narx * kg));
        }
    }
}
