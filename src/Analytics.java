import java.util.*;

class PageEvent {
    String url;
    String userId;
    String source;

    PageEvent(String url, String userId, String source) {
        this.url = url;
        this.userId = userId;
        this.source = source;
    }
}

public class Analytics {

    // pageUrl -> visit count
    private HashMap<String, Integer> pageViews = new HashMap<>();

    // pageUrl -> unique visitors
    private HashMap<String, Set<String>> uniqueVisitors = new HashMap<>();

    // traffic source -> count
    private HashMap<String, Integer> sourceCount = new HashMap<>();

    // Process incoming event
    public void processEvent(PageEvent event) {

        // Count page views
        pageViews.put(event.url,
                pageViews.getOrDefault(event.url, 0) + 1);

        // Track unique visitors
        uniqueVisitors.putIfAbsent(event.url, new HashSet<>());
        uniqueVisitors.get(event.url).add(event.userId);

        // Count traffic sources
        sourceCount.put(event.source,
                sourceCount.getOrDefault(event.source, 0) + 1);
    }

    // Display dashboard
    public void getDashboard() {

        System.out.println("\nTop Pages:");

        // Sort pages by views
        List<Map.Entry<String, Integer>> list =
                new ArrayList<>(pageViews.entrySet());

        list.sort((a, b) -> b.getValue() - a.getValue());

        int rank = 1;

        for (Map.Entry<String, Integer> entry : list) {

            if (rank > 10) break;

            String page = entry.getKey();
            int views = entry.getValue();
            int unique = uniqueVisitors.get(page).size();

            System.out.println(rank + ". " + page +
                    " - " + views + " views (" + unique + " unique)");

            rank++;
        }

        System.out.println("\nTraffic Sources:");
        for (Map.Entry<String, Integer> entry : sourceCount.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
    }

    public static void main(String[] args) {

        RealTimeAnalytics analytics = new RealTimeAnalytics();

        analytics.toString(
                new PageEvent("/article/breaking-news", "user_123", "google"));

        analytics.toString(
                new PageEvent("/article/breaking-news", "user_456", "facebook"));

        analytics.toString(
                new PageEvent("/sports/championship", "user_789", "direct"));

        analytics.toString(
                new PageEvent("/sports/championship", "user_123", "google"));

        analytics.toString(
                new PageEvent("/article/breaking-news", "user_123", "google"));

        analytics.getDashboard();
    }
}