import java.util.Scanner;
public class Task_6 {
    public static void main(String[] args) {

        for (int i = 100; i <= 999; i++) {
            if (i / 100 == 3 && i % 10 == 3) {
                System.out.print(i + " ");
            }
        }
    }
}