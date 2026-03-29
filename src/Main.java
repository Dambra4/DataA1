import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Меню заданий ---");
            System.out.println("1 - Сумма квадратов первых n положительных целых чисел");
            System.out.println("2 - Сумма первых n элементов массива");
            System.out.println("3 - Сумма первых n степеней основания b");
            System.out.println("4 - Вывод последовательности из N элементов в обратном порядке");
            System.out.println("0 - Выход");
            System.out.print("Выберите задание (0-4): ");

            int choice = sc.nextInt();

            if (choice == 0) {
                System.out.println("Выход из программы.");
                break;
            }

            switch (choice) {
                case 1:
                    System.out.print("Введите n: ");
                    int n1 = sc.nextInt();
                    System.out.println("Результат: " + Task1.sumOfSquares(n1));
                    break;

                case 2:
                    System.out.print("Введите количество элементов n: ");
                    int n2 = sc.nextInt();
                    int[] arr = new int[n2];
                    System.out.println("Введите элементы массива:");
                    for (int i = 0; i < n2; i++) {
                        arr[i] = sc.nextInt();
                    }
                    System.out.println("Результат: " + Task2.sumOfArray(arr, n2));
                    break;

                case 3:
                    System.out.print("Введите основание b: ");
                    int b = sc.nextInt();
                    System.out.print("Введите максимальную степень n: ");
                    int n3 = sc.nextInt();
                    System.out.println("Результат: " + Task3.sumOfPowers(b, n3));
                    break;

                case 4:
                    System.out.print("Введите количество элементов N: ");
                    int n4 = sc.nextInt();
                    System.out.println("Введите последовательность:");
                    Task4.reverseSequence(n4, sc);
                    System.out.println(); // Перенос строки после вывода
                    break;

                default:
                    System.out.println("Неверный выбор. Пожалуйста, введите число от 0 до 4.");
            }
        }
        sc.close();
    }
}