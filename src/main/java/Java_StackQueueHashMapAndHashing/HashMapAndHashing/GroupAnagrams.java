/*
 * Problem: Group words that contain the same letters.
 * Run the example and print the result.
 */
package Java_StackQueueHashMapAndHashing.HashMapAndHashing;

import java.util.*;

public class GroupAnagrams {
    public static void main(String[] args) {
        String[] words = {"eat", "tea", "bat", "ate"};
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String word : words) {
            // Sorted letters give anagrams the same key.
            char[] letters = word.toCharArray();
            Arrays.sort(letters);
            String key = new String(letters);
            if (!groups.containsKey(key)) { groups.put(key, new ArrayList<>()); }
            groups.get(key).add(word);
        }
        System.out.println(groups.values());
    }
}
