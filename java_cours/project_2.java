import java.util.Scanner;
public class project_2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("a =");
        int a = scanner.nextInt();
        System.out.print("b =");
        int b = scanner.nextInt();
        System.out.print(" c =");
        int c = scanner.nextInt();
        if ((a >= b && a <= c) || (a >= c && a <= b)) {


            System.out.println("O'rtadagi son: " + a);
        }
         else if  ((b >= a && b <= c) || (b >= c && b <= a)) {
            System.out.println("O'rtadagi son: " + b);
        } else {
            System.out.println("O'rtadagi son: " + c);
        }
    }}
