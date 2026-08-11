package DAY6;

public class Task_11 {
    public static void main(String[] args) {

        for (int i = 10; i <= 99; i++) {
            int on = i / 10;
            int bir = i % 10;

            int yigindi = on + bir;

            if (yigindi > 12) {
                System.out.print(i + " ");
            }
        }
    }
}