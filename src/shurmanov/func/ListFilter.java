package shurmanov.func;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


@FunctionalInterface
interface Predicate<T> {
    boolean test(T t);
}

public class ListFilter {

    public static <T> List<T> filter(List<T> list, Predicate<T> predicate) {
        List<T> result = new ArrayList<>();
        for (T item : list) {
            if (predicate.test(item)) {
                result.add(item);
            }
        }
        return result;
    }
    public static void test() {
        List<String> strings = List.of("qwerty", "asdfg", "zx");
        List<String> filteredStrings = filter(strings, s -> s.length() >= 3);
        System.out.println("Отфильтрованные строки: " + filteredStrings);

        List<Integer> numbers = List.of(1, -3, 7);
        List<Integer> negatives = filter(numbers, n -> n <= 0);
        System.out.println("Отфильтрованные числа: " + negatives);

        List<int[]> arrays = List.of(
                new int[]{-1, -5, 0},
                new int[]{1, -3, -7},
                new int[]{-2, -3, -4}
        );

        List<int[]> noPositive = filter(arrays, arr -> {
            for (int v : arr) {
                if (v > 0) {
                    return false;
                }
            }
            return true;
        });
        System.out.println("Отфильтрованные массивы: " + noPositive);
        for (int[] arr : noPositive) {
            System.out.println(Arrays.toString(arr));
        }

    }



}
