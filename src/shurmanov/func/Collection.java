package shurmanov.func;
import java.util.List;

@FunctionalInterface
interface Supplier<P> {
    P get();
}
@FunctionalInterface
interface Accumulator<P, T> {
    void add(P collection, T value);
}
public class Collection {

    public static <T, P> P collect(
            List<T> source,
            Supplier<P> supplier,
            Accumulator<P, T> accumulator
    ) {
        P result = supplier.get();

        for (T value : source) {
            accumulator.add(result, value);
        }
        return result;
    }

    public static void test() {
        List<Integer> numbers = List.of(1, -3, 7);

        List<List<Integer>> result = Collection.collect(
                numbers,
                () -> List.of(new java.util.ArrayList<>(), new java.util.ArrayList<>()),
                (lists, value) -> {
                    if (value > 0) lists.get(0).add(value);
                    else if (value < 0) lists.get(1).add(value);
                }
        );
        System.out.println("Положительные числа: " + result.get(0));
        System.out.println("Отрицательные числа: " + result.get(1));

    }
}
