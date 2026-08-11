import java.util.Scanner;

public class Task_9 {
    public static void main(String[] args) {

        for (int i = 100; i <= 999; i++) {
            int yuz = i / 100;
            int on = i / 10 % 10;
            int bir = i % 10;

            int yigindi = yuz + on + bir;

            if (yigindi == 20) {
                System.out.print(i + " ");
            }
        }
    }
}