import java.util.Scanner;

public class Task_10 {
    public static void main(String[] args) {

        int count = 0;

        for (int i = 100; i <= 999; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                count++;
            }
        }

        System.out.println("Soni: " + count);
    }
}
