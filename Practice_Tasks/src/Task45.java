interface A {

    default void hello() {
        System.out.println("Hello from A");
    }
}

interface B {

    default void hello() {
        System.out.println("Hello from B");
    }
}

class C implements A, B {

    public void hello() {

        System.out.println("Calling A:");
        A.super.hello();

        System.out.println("Calling B:");
        B.super.hello();
    }
}

public class Task45 {
    public static void main(String[] args) {

        C obj = new C();

        obj.hello();
    }
}