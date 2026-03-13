import java.util.*;

class Autocomplete {

    HashMap<String, Integer> queryFreq = new HashMap<>();

    public void addQuery(String query) {
        queryFreq.put(query, queryFreq.getOrDefault(query, 0) + 1);
    }

    public List<String> search(String prefix) {

        List<String> results = new ArrayList<>();

        for (String q : queryFreq.keySet()) {
            if (q.startsWith(prefix)) {
                results.add(q);
            }
        }

        results.sort((a, b) -> queryFreq.get(b) - queryFreq.get(a));

        return results.subList(0, Math.min(10, results.size()));
    }
}