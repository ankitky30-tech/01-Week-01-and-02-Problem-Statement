import java.util.*;

class PlagiarismDetector {

    private Map<String, Set<String>> ngramIndex = new HashMap<>();

    public void indexDocument(String docId, String text) {

        String[] words = text.split("\\s+");
        int n = 5;

        for (int i = 0; i <= words.length - n; i++) {

            StringBuilder ngram = new StringBuilder();

            for (int j = i; j < i + n; j++)
                ngram.append(words[j]).append(" ");

            String key = ngram.toString().trim();

            ngramIndex.putIfAbsent(key, new HashSet<>());
            ngramIndex.get(key).add(docId);
        }
    }

    public int compareDocument(String docId, String text) {

        String[] words = text.split("\\s+");
        int n = 5;

        int matches = 0;

        for (int i = 0; i <= words.length - n; i++) {

            StringBuilder ngram = new StringBuilder();

            for (int j = i; j < i + n; j++)
                ngram.append(words[j]).append(" ");

            String key = ngram.toString().trim();

            if (ngramIndex.containsKey(key))
                matches++;
        }

        return matches;
    }

    public static void main(String[] args) {

        PlagiarismDetector detector = new PlagiarismDetector();

        detector.indexDocument("doc1", "this is a simple plagiarism detection system example");

        int matches = detector.compareDocument("doc2",
                "this is a simple plagiarism detection test");

        System.out.println("Matching ngrams: " + matches);
    }
}