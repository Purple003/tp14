package ex9;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public class Memoizer {
    public static void main(String[] args) {
        Function<Integer, Long> fibonacciMemoized = memoize(n -> {
            if (n <= 1) return (long) n;
            return fibonacciMemoized.apply(n - 1) + fibonacciMemoized.apply(n - 2);
        });

        System.out.println("fibonacci(10) = " + fibonacciMemoized.apply(10));
        System.out.println("Deuxième appel memoized: " + fibonacciMemoized.apply(10));
    }

    public static <T, R> Function<T, R> memoize(Function<T, R> function) {
        Map<T, R> cache = new ConcurrentHashMap<>();
        return input -> cache.computeIfAbsent(input, function);
    }
}
