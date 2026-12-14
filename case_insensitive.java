import java.util.Arrays;
public class case_insensitive { 
    public static void rankPlayers(String[] players, int[] scores) {
        Integer[] indexes = new Integer[players.length];
        for (int i = 0; i < players.length; i++) {
            indexes[i] = i;
        }
        Arrays.sort(indexes, (a, b) -> {
            int result = Integer.compare(scores[b], scores[a]);
            if (result == 0) {
                return players[a].compareToIgnoreCase(players[b]);
            }
            return result;
        });
        for (int i : indexes) {
            System.out.println(players[i] + " - " + scores[i]);
        }
    }
    public static void main(String[] args) {
        String[] players = {"Bhavi", "anu", "CHARU", "Divya"};
        int[] scores = {90, 95, 90, 95};
        rankPlayers(players, scores);
    }
}