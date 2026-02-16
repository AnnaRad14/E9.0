package ex2;
import java.util.Arrays;

class MyList<T> {
    private Object[] elements;
    private int size;

    public MyList() {
        elements = new Object[10];
        size = 0;
    }

    public void add(T element) {
        if (size == elements.length) {
            elements = Arrays.copyOf(elements, elements.length * 2); // збільшуємо масив
        }
        elements[size++] = element;
    }

    @SuppressWarnings("unchecked")
    public T get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Індекс поза межами: " + index);
        }
        return (T) elements[index];
    }

    public int size() {
        return size;
    }
}

public class Main {
    public static void main(String[] args) {
        MyList<String> list = new MyList<>();
        list.add("Аня");
        list.add("Богдан");
        list.add("Віталій");

        System.out.println("Розмір списку: " + list.size());
        for (int i = 0; i < list.size(); i++) {
            System.out.println("Елемент " + i + ": " + list.get(i));
        }
    }
}
