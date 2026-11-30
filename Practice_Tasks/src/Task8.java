class Counter {

    static int objectCount = 0;
    int incrementCount = 0;

    Counter() {
        objectCount++;
    }

    void increment() {
        incrementCount++;
    }
}

public class Task8 {
    public static void main(String[] args) {

        Counter c1 = new Counter();
        Counter c2 = new Counter();
        Counter c3 = new Counter();

        c1.increment();
        c1.increment();

        c2.increment();

        c3.increment();
        c3.increment();
        c3.increment();

        System.out.println("Total Objects: " + Counter.objectCount);

        System.out.println("C1 increments: " + c1.incrementCount);
        System.out.println("C2 increments: " + c2.incrementCount);
        System.out.println("C3 increments: " + c3.incrementCount);
    }
}