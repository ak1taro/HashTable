import java.util.*;

class PlagiarismDetector {

    HashMap<String, Set<String>> index = new HashMap<>();

    public List<String> generateNGrams(String text, int n) {

        String[] words = text.split(" ");
        List<String> grams = new ArrayList<>();

        for (int i = 0; i <= words.length - n; i++) {
            String gram = String.join(" ", Arrays.copyOfRange(words, i, i + n));
            grams.add(gram);
        }
        return grams;
    }

    public void addDocument(String docId, String text) {

        for (String gram : generateNGrams(text, 5)) {
            index.putIfAbsent(gram, new HashSet<>());
            index.get(gram).add(docId);
        }
    }
}