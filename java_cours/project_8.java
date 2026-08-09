import java.util.Scanner;

public class project_8 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Yoshni kiriting (20-69): ");
        int age = scanner.nextInt();

        if (age >= 20 && age <= 69) {

            int tens = age / 10;
            int ones = age % 10;

            String tenWord = "";
            String oneWord = "";

            switch (tens) {
                case 2:
                    tenWord = "yigirma";
                    break;
                case 3:
                    tenWord = "o'ttiz";
                    break;
                case 4:
                    tenWord = "qirq";
                    break;
                case 5:
                    tenWord = "ellik";
                    break;
                case 6:
                    tenWord = "oltmish";
                    break;
            }

            switch (ones) {
                case 1:
                    oneWord = "bir";
                    break;
                case 2:
                    oneWord = "ikki";
                    break;
                case 3:
                    oneWord = "uch";
                    break;
                case 4:
                    oneWord = "to'rt";
                    break;
                case 5:
                    oneWord = "besh";
                    break;
                case 6:
                    oneWord = "olti";
                    break;
                case 7:
                    oneWord = "yetti";
                    break;
                case 8:
                    oneWord = "sakkiz";
                    break;
                case 9:
                    oneWord = "to'qqiz";
                    break;
            }

            if (ones == 0) {
                System.out.println(tenWord + " yosh");
            } else {
                System.out.println(tenWord + " " + oneWord + " yosh");
            }

        } else {
            System.out.println("20-69 oralig'ida yosh kiriting!");
        }
    }
}