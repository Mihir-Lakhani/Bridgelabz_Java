/*
 * Problem: Store keyed values with generic types.
 * Run the example and print the result.
 */
package Java_Generics;

import java.util.HashMap;

public class GenericCache {
    static class Cache<K, V> {
        private HashMap<K, V> values = new HashMap<>();
        void put(K key, V value) { values.put(key, value); }
        V get(K key) { return values.get(key); }
    }
    public static void main(String[] args) {
        Cache<Integer, String> cache = new Cache<>();
        // The key and value types are fixed when we make the cache.
        cache.put(1, "Book");
        System.out.println(cache.get(1));
    }
}
