import java.util.Scanner;

public class project_5 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Oy raqamini kiriting: ");
        int month = scanner.nextInt();

        if (month >= 3 && month <= 5) {
            System.out.println("Bahor");
        } else if (month >= 6 && month <= 8) {
            System.out.println("Yoz");
        } else if (month >= 9 && month <= 11) {
            System.out.println("Kuz");
        } else if (month == 12 || month == 1 || month == 2) {
            System.out.println("Qish");
        } else {
            System.out.println("Bunday oy mavjud emas!");
        }
    }
}