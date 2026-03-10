package shurmanov.func;

import java.util.List;

@FunctionalInterface
interface Reducer<T> {
    T apply(T a, T b);
}

public class Socr {

    public static <T> T reduce(List<T> list, Reducer<T> reducer, T identity) {
        T result = identity;
        for (T item : list) {
            result = reducer.apply(result, item);
        }
        return result;
    }

    public static void test() {
        List<String> strings = List.of ("qwerty", "asdfg", "zx");

        String result = Socr.reduce(strings, (a, b) -> a + b, "");
        System.out.println("Итоговая строка: " + result);

        List<Integer> numbers = List.of (1, -3, 7);
        Integer sum = Socr.reduce(numbers, Integer::sum, 0);
        System.out.println("Сумма чисел: " + sum);

        List<int[]> lists = List.of (
                new int[]{1, 5, 2},
                new int[]{-1, -3, 0},
                new int[]{7, 3, 9}
        );

        List<Integer> sizes = func.map(lists, arr -> arr.length);
        Integer total = Socr.reduce(sizes, Integer::sum, 0);
        System.out.println("Общее количество элементов во всех массивах: " + total);


    }
}
