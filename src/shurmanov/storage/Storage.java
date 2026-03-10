package shurmanov.storage;

public class Storage<T> {
    private final T value;

    public Storage(T value) {
        this.value = value;
    }

    public T getValue(T alternative) {
        return value != null ? value : alternative;
    }

    @Override
    public String toString() {
        return "Storage{" + value + "}";
    }

    public static void test() {
        Storage<Integer> s1 = new Storage<>(null);
        System.out.println(s1.getValue(0));

        Storage<Integer> s2 = new Storage<>(99);
        System.out.println(s2.getValue(-1));

        Storage<String> s3 = new Storage<>(null);
        System.out.println(s3.getValue("default"));

        Storage<String> s4 = new Storage<>("hello");
        System.out.println(s4.getValue("hello world"));

    }
}
