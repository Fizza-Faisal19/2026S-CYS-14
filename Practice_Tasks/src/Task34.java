class A {

    static {
        System.out.println("A Static Block");
    }

    {
        System.out.println("A Instance Block");
    }

    A() {
        System.out.println("A Constructor");
    }
}

class B extends A {

    static {
        System.out.println("B Static Block");
    }

    {
        System.out.println("B Instance Block");
    }

    B() {
        System.out.println("B Constructor");
    }
}

public class Task34 {
    public static void main(String[] args) {

        System.out.println("First Object");
        B obj1 = new B();

        System.out.println("Second Object");
        B obj2 = new B();
    }
}