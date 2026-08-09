import java.util.Scanner;

public class project_7 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Oy raqamini kiriting: ");
        int month = scanner.nextInt();

        switch (month) {
            case 1:
                System.out.println("31 kun");
                break;
            case 2:
                System.out.println("28 kun");
                break;
            case 3:
                System.out.println("31 kun");
                break;
            case 4:
                System.out.println("30 kun");
                break;
            case 5:
                System.out.println("31 kun");
                break;
            case 6:
                System.out.println("30 kun");
                break;
            case 7:
                System.out.println("31 kun");
                break;
            case 8:
                System.out.println("31 kun");
                break;
            case 9:
                System.out.println("30 kun");
                break;
            case 10:
                System.out.println("31 kun");
                break;
            case 11:
                System.out.println("30 kun");
                break;
            case 12:
                System.out.println("31 kun");
                break;
            default:
                System.out.println("Bunday oy mavjud emas!");
        }
    }
}