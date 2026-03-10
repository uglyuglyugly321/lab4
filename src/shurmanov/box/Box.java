package shurmanov.box;

public class Box<T> {

    private T value;

    public boolean isEmpty() {
        return value == null;
    }

    public void put(T value) {
        if (this.value != null) {
            throw new IllegalStateException("Коробка не пуста");
        }
        this.value = value;
    }

    public T get() {
        T temp = value;
        value = null;
        return temp;
    }

    @Override
    public String toString() {
        return "Box{" + value + "}";


    }
    public static void test() {
        Box<Integer> box = new Box<>();
        box.put(3);

        System.out.println("Содержимое коробки: " + box);

    }
}

