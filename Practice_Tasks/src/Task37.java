import java.util.Objects;

final class Money {

    private final int amount;

    Money(int amount) {
        this.amount = amount;
    }

    Money add(Money m) {
        return new Money(this.amount + m.amount);
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (!(obj instanceof Money))
            return false;

        Money m = (Money) obj;

        return this.amount == m.amount;
    }

    @Override
    public int hashCode() {
        return Objects.hash(amount);
    }

    public String toString() {
        return amount + " rupees";
    }
}

public class Task37 {
    public static void main(String[] args) {

        Money m1 = new Money(500);
        Money m2 = new Money(300);

        Money m3 = m1.add(m2);

        Money m4 = new Money(500);

        System.out.println("Total: " + m3);

        System.out.println("Using == : " + (m1 == m4));

        System.out.println("Using equals: " + m1.equals(m4));
    }
}