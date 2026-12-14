import java.util.Arrays;
public class packed_byte {
    public static int firstDiffIndex(byte[] primary, byte[] replica) {
        return Arrays.mismatch(primary, replica);
    }
    public static void main(String[] args) {
        byte[] primary = {10, 20, 30, 40, 50};
        byte[] replica = {10, 20, 35, 40, 50};
        int result = firstDiffIndex(primary, replica);
        System.out.println("First different index: " + result);
    }
}
