package shurmanov.func;

import java.util.ArrayList;
import java.util.List;

@FunctionalInterface
interface Function<T, P> {
    P apply(T t);
}

public class func {

    public static <T, P> List<P> map(List<T> list, Function<T, P> func) {
        List<P> result = new ArrayList<>();
        for (T item : list) {
            result.add(func.apply(item));
        }
        return result;
    }

    public static void test() {
        List<String> strings = List.of("qwerty", "asdfg", "zx");
        List<Integer> lenghts = map(strings, String::length);
        System.out.println("Длины строк: " + lenghts);

        List<Integer> numbers = List.of(1, -3, 7);
        List<Integer> positive = map(numbers, n -> Math.max(0, n));
        System.out.println("Положительные числа: " + positive);

        List<int[]> arrays = List.of(
                new int[]{1, 5, 2},
                new int[]{-1, -3, 0},
                new int[]{7, 3, 9}
        );
        List<Integer> maxValues = map(arrays, arr -> {
            int max = arr[0];
            for (int v : arr) if (v > max) max = v;

            return max;
        });
        System.out.println("Максимальные значения массивов: " + maxValues);


    }
}
