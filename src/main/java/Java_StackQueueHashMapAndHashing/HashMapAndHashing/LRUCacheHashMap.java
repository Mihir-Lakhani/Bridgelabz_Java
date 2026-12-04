/*
 * Problem: Remove the least recently used item when a small cache is full.
 * Run the example and print the result.
 */
package Java_StackQueueHashMapAndHashing.HashMapAndHashing;

import java.util.LinkedHashMap;

public class LRUCacheHashMap {
    public static void main(String[] args) {
        LinkedHashMap<Integer, String> cache = new LinkedHashMap<>(4, 0.75f, true);
        cache.put(1, "A"); cache.put(2, "B");
        // Reading key 1 makes it the most recent item.
        cache.get(1);
        if (cache.size() == 2) {
            // The first key is the least recently used one.
            int oldest = cache.keySet().iterator().next();
            cache.remove(oldest);
        }
        cache.put(3, "C");
        System.out.println(cache);
    }
}
