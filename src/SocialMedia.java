import java.util.*;

public class SocialMedia {

    // username -> userId
    private HashMap<String, Integer> users = new HashMap<>();

    // username -> attempt count
    private HashMap<String, Integer> attempts = new HashMap<>();

    // Constructor (simulate existing users)
    public void UsernameChecker() {
        users.put("john_doe", 101);
        users.put("admin", 1);
        users.put("alex", 102);
    }

    // Check username availability
    public boolean checkAvailability(String username) {

        // Increase attempt count
        attempts.put(username, attempts.getOrDefault(username, 0) + 1);

        return !users.containsKey(username);
    }

    // Suggest alternatives
    public List<String> suggestAlternatives(String username) {

        List<String> suggestions = new ArrayList<>();

        suggestions.add(username + "1");
        suggestions.add(username + "2");
        suggestions.add(username.replace("_", "."));

        return suggestions;
    }

    // Find most attempted username
    public String getMostAttempted() {

        String mostAttempted = "";
        int max = 0;

        for (Map.Entry<String, Integer> entry : attempts.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                mostAttempted = entry.getKey();
            }
        }

        return mostAttempted + " (" + max + " attempts)";
    }

    public static void main(String[] args) {

        UsernameChecker checker = new UsernameChecker();

        System.out.println("checkAvailability(\"john_doe\") → " +
                checker.checkAvailability("john_doe"));

        System.out.println("checkAvailability(\"jane_smith\") → " +
                checker.checkAvailability("jane_smith"));

        System.out.println("Suggestions for john_doe → " +
                checker.suggestAlternatives("john_doe"));

        System.out.println("Most attempted username → " +
                checker.getMostAttempted());
    }
}