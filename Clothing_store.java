import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
class Clothing_store {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Set<Integer> unpaired = new HashSet<>();
        int pairs = 0;
        for (int i = 0; i < n; i++) {
            int item = sc.nextInt();
            if (unpaired.contains(item)) {
                pairs++;
                unpaired.remove(item);
            } else {
                unpaired.add(item);
            }
        }
        System.out.println(pairs);
        sc.close();
    }
}
