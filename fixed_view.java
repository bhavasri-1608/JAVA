import java.util.Arrays;
import java.util.List;

public class fixed_view {
    public static List<String> resetShiftRoster(
            String[] roster, String defaultRole) {
        Arrays.fill(roster, defaultRole);
        return Arrays.asList(roster);
    }
    public static void main(String[] args) {
        String[] roster = {
            "Manager", "Developer", "Tester", "Designer"
        };
        List<String> list = resetShiftRoster(roster, "OPEN");
        System.out.println("After reset: " + list);
        list.set(0, "Team Leader");
        System.out.println("After modification: "
                + Arrays.toString(roster));
        try {
            list.add("Intern");
        } catch (UnsupportedOperationException e) {
            System.out.println("Cannot add new elements!");
        }
    }
}
