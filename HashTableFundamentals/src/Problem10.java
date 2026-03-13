import java.util.*;

class LRUCache extends LinkedHashMap<String, String> {

    int capacity;

    LRUCache(int capacity) {
        super(capacity, 0.75f, true);
        this.capacity = capacity;
    }

    protected boolean removeEldestEntry(Map.Entry<String, String> eldest) {
        return size() > capacity;
    }
}

class MultiLevelCache {

    LRUCache L1 = new LRUCache(10000);
    LRUCache L2 = new LRUCache(100000);

    public String getVideo(String videoId) {

        if (L1.containsKey(videoId))
            return "L1 HIT";

        if (L2.containsKey(videoId)) {
            String data = L2.get(videoId);
            L1.put(videoId, data);
            return "L2 HIT";
        }

        String data = "VideoData";
        L2.put(videoId, data);
        return "DB HIT";
    }
}