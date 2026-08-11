package DAY6;

public  class Task_4{
    public static void main(String[] args) {

        for (int i = 10; i <= 99; i++) {
            if (i / 10 == 8 || i % 10 == 8) {
                System.out.print(i + " ");
            }
        }
    }
}
