public class Task1 {
    public static int sumOfSquares(int n) {
        if (n == 1) {
            return 1;
        }
        return (n * n) + sumOfSquares(n - 1);
    }
}
