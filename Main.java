import java.util.Arrays;
public class Main {
    public static boolean areSheetsEqual(Object[][] a, Object[][] b) {
        return Arrays.deepEquals(a, b);
    }
    public static int sheetDigest(Object[][] grid) {
        return Arrays.deepHashCode(grid);
    }
    public static void main(String[] args) {
        Object[][] a = {
            {"Bhavii", 20, 95.5},
            {"Java", 100}
        };
        Object[][] b = {
            {"Bhavii", 20, 95.5},
            {"Java", 100}
        };
        System.out.println("Are equal: " + areSheetsEqual(a, b));
        System.out.println("Digest A: " + sheetDigest(a));
        System.out.println("Digest B: " + sheetDigest(b));
    }
}
