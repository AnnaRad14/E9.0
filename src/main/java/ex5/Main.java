package ex5;

class MyClass {

    public static <T> T factoryMethod(Class<T> clazz) {
        try {
            return clazz.getDeclaredConstructor().newInstance(); // створює новий екземпляр T
        } catch (Exception e) {
            throw new RuntimeException("Не вдалося створити екземпляр класу: " + clazz.getName(), e);
        }
    }
}

class Sample {
    public void sayHello() {
        System.out.println("екземпляр Sample");
    }
}

public class Main {
    public static void main(String[] args) {
        Sample obj = MyClass.factoryMethod(Sample.class);
        obj.sayHello();

        String str = MyClass.factoryMethod(String.class);
        System.out.println("Створено об'єкт String: \"" + str + "\"");
    }
}

