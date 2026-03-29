import java.util.Scanner;

public class Task4 {
    public static void reverseSequence(int n, Scanner sc) {
        if (n == 0) {
            return;
        }
        int number = sc.nextInt();
        reverseSequence(n - 1, sc);
        System.out.print(number + " ");
    }
}