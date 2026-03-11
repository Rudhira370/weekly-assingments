import java.util.*;

public class Plagiarism {

    // n-gram -> set of document IDs
    private HashMap<String, Set<String>> ngramIndex = new HashMap<>();

    // documentId -> document text
    private HashMap<String, String> documents = new HashMap<>();

    private final int N = 5; // 5-gram

    // Add document to database
    public void addDocument(String docId, String text) {
        documents.put(docId, text);

        List<String> ngrams = generateNGrams(text);

        for (String gram : ngrams) {
            ngramIndex.putIfAbsent(gram, new HashSet<>());
            ngramIndex.get(gram).add(docId);
        }
    }

    // Generate n-grams
    private List<String> generateNGrams(String text) {

        String[] words = text.toLowerCase().split("\\s+");
        List<String> grams = new ArrayList<>();

        for (int i = 0; i <= words.length - N; i++) {

            StringBuilder gram = new StringBuilder();

            for (int j = 0; j < N; j++) {
                gram.append(words[i + j]).append(" ");
            }

            grams.add(gram.toString().trim());
        }

        return grams;
    }

    // Analyze document for plagiarism
    public void analyzeDocument(String docId, String text) {

        List<String> ngrams = generateNGrams(text);

        HashMap<String, Integer> matchCount = new HashMap<>();

        for (String gram : ngrams) {

            if (ngramIndex.containsKey(gram)) {

                for (String existingDoc : ngramIndex.get(gram)) {
                    matchCount.put(existingDoc,
                            matchCount.getOrDefault(existingDoc, 0) + 1);
                }
            }
        }

        System.out.println("Extracted " + ngrams.size() + " n-grams");

        for (Map.Entry<String, Integer> entry : matchCount.entrySet()) {

            double similarity = (entry.getValue() * 100.0) / ngrams.size();

            System.out.println("Found " + entry.getValue()
                    + " matching n-grams with \"" + entry.getKey() + "\"");

            System.out.printf("Similarity: %.2f%%", similarity);

            if (similarity > 50) {
                System.out.println(" (PLAGIARISM DETECTED)");
            } else if (similarity > 10) {
                System.out.println(" (Suspicious)");
            } else {
                System.out.println();
            }
        }
    }

    public static void main(String[] args) {

        PlagiarismDetector detector = new PlagiarismDetector();

        detector.addDocument("essay_089.txt",
                "machine learning is a powerful tool for data analysis and prediction");

        detector.addDocument("essay_092.txt",
                "machine learning is a powerful tool for data analysis and prediction in modern systems");

        String newEssay = "machine learning is a powerful tool for data analysis";

        detector.analyzeDocument("essay_123.txt", newEssay);
    }
}