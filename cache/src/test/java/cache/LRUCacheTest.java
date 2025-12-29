package cache;

public class LRUCacheTest {
    public static void main(String[] args) {
        LRUCache<Integer, String> cache = new LRUCache<>(2);
        cache.put(1, "A");
        cache.put(2, "B");
        cache.get(1);
        cache.put(3, "C");

        assert cache.get(2) == null : "LRU eviction failed";
        System.out.println("LRU Cache test passed");
    }
}
