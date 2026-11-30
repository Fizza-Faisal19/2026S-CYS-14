// Generic Pair class
class Pair<K, V> {
    K key;
    V value;

    Pair(K key, V value) {
        this.key = key;
        this.value = value;
    }

    void display() {
        System.out.println("Key: " + key);
        System.out.println("Value: " + value);
    }
}

// Student class implementing Comparable
class Task47Student implements Comparable<Task47Student> {
    String name;
    int marks;

    Task47Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public int compareTo(Task47Student s) {
        return Integer.compare(this.marks, s.marks);
    }

    @Override
    public String toString() {
        return name + " " + marks;
    }
}

// Main class
public class Task47 {

    // Generic method to find maximum value
    public static <T extends Comparable<T>> T max(T[] arr) {

        if (arr == null || arr.length == 0) {
            throw new IllegalArgumentException("Array cannot be empty");
        }

        T largest = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i].compareTo(largest) > 0) {
                largest = arr[i];
            }
        }

        return largest;
    }

    public static void main(String[] args) {

        // Testing Pair class
        Pair<Integer, String> p = new Pair<>(1, "Java");
        p.display();

        // Testing with Integer array
        Integer[] numbers = {10, 50, 30, 20};
        System.out.println("Maximum Number: " + max(numbers));

        // Testing with String array
        String[] words = {"Apple", "Orange", "Banana"};
        System.out.println("Maximum String: " + max(words));

        // Testing with Student array
        Task47Student[] students = {
                new Task47Student("Ali", 75),
                new Task47Student("Sara", 95),
                new Task47Student("Ahmed", 80)
        };

        System.out.println("Top Student: " + max(students));
    }
}