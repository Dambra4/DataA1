public class Task3 {
    public static int sumOfPowers(int b, int n) {
        if (n == 0) {
            return 1;
        }
        return (int) Math.pow(b, n) + sumOfPowers(b, n - 1);
    }
}