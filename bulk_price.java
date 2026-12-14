import java.util.Arrays;
public class bulk_price {
    public static double[] computeDailyBalances(
            double initialCapital, double[] factors) {
        double[] balances = Arrays.copyOf(factors, factors.length);
        Arrays.parallelPrefix(balances, (a, b) -> a * b);
        for (int i = 0; i < balances.length; i++) {
            balances[i] *= initialCapital;
        }
        Arrays.stream(balances).forEach(value -> {
            if (!Double.isFinite(value)) {
                throw new ArithmeticException("Invalid balance");
            }
        });
        return balances;
    }
    public static void main(String[] args) {
        double initialCapital = 1000;
        double[] factors = {1.01, 0.99, 1.02};
        double[] result = computeDailyBalances(
                initialCapital, factors);
        System.out.println(Arrays.toString(result));
    }
}
