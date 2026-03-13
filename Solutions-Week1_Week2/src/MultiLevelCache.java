import java.util.*;

class MultiLevelCache {

    private LinkedHashMap<String, String> L1 =
            new LinkedHashMap<>(10000, 0.75f, true);

    private Map<String, String> L2 = new HashMap<>();

    public String getVideo(String id) {

        if (L1.containsKey(id)) {
            System.out.println("L1 Cache HIT");
            return L1.get(id);
        }

        if (L2.containsKey(id)) {

            System.out.println("L2 Cache HIT");

            String data = L2.get(id);
            promoteToL1(id, data);

            return data;
        }

        System.out.println("L3 Database HIT");

        String data = "VideoData:" + id;

        L2.put(id, data);

        return data;
    }

    private void promoteToL1(String id, String data) {

        if (L1.size() >= 10000) {

            String oldest = L1.keySet().iterator().next();
            L1.remove(oldest);
        }

        L1.put(id, data);
    }

    public static void main(String[] args) {

        MultiLevelCache cache = new MultiLevelCache();

        cache.getVideo("video123");
        cache.getVideo("video123");
    }
}