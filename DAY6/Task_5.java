import java.util.Scanner;
public class Task_5 {
    public static void main(String[] args) {

        for (int i = 100; i <= 999; i++) {
            if (i / 10 % 10 == 7) {
                System.out.print(i + " ");
            }
        }
    }
}