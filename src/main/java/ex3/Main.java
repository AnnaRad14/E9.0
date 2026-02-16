package ex3;

import java.util.Arrays;

class MyDictionary<K, V> {
    private Object[][] elements;
    private int size;

    public MyDictionary() {
        elements = new Object[10][2];
        size = 0;
    }

    public void add(K key, V value) {
        if (size == elements.length) {
            elements = Arrays.copyOf(elements, elements.length * 2);
        }
        elements[size][0] = key;
        elements[size][1] = value;
        size++;
    }

    @SuppressWarnings("unchecked")
    public Object[] get(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Індекс поза межами: " + index);
        }
        return (Object[]) elements[index];
    }

    // Властивість тільки для читання - розмір
    public int size() {
        return size;
    }
}

public class Main {
    public static void main(String[] args) {
        MyDictionary<String, Integer> dict = new MyDictionary<>();
        dict.add("Аня", 25);
        dict.add("Богдан", 30);

        System.out.println("Розмір словника: " + dict.size());
        for (int i = 0; i < dict.size(); i++) {
            Object[] pair = dict.get(i);
            System.out.println("Пара " + i + ": ключ = " + pair[0] + ", значення = " + pair[1]);
        }
    }
}
