import java.util.*;
import java.util.Scanner;
public class Valley {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String steps = sc.next();
        int altitude = 0;
        int valleys = 0;
        for (int i = 0; i < n; i++) {
            if (steps.charAt(i) == 'U') {
                altitude++;
            } else {
                altitude--;
            }
            if (altitude == 0 && steps.charAt(i) == 'U') {
                valleys++;
            }
        }
        System.out.println(valleys);
        sc.close();
    }
}