import java.util.Arrays;
public class capacity_expansion {
    public static String[] growQueue(String[] current, int newCapacity) {
        if (newCapacity < current.length) {
            throw new IllegalArgumentException("New capacity is too small");
        }
        return Arrays.copyOf(current, newCapacity);
    }
    public static void main(String[] args) {
        String[] events = {"Login", "Logout", "Payment"};
        String[] newEvents = growQueue(events, 6);
        System.out.println(Arrays.toString(newEvents));
    }
}
