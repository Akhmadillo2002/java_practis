import java.util.Scanner;

public class Task_7 {
    public static void main(String[] args) {

        for (int i = 100; i <= 999; i++) {
            int yuz = i / 100;
            int bir = i % 10;

            if (yuz == bir) {
                System.out.print(i + " ");
            }
        }
    }
}