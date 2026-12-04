/*
 * Problem: Check whether two strings use the same character pattern.
 * Run the example and print the result.
 */
package Java_StackQueueHashMapAndHashing.HashMapAndHashing;

import java.util.HashMap;
import java.util.HashSet;

public class IsomorphicStrings {
    public static void main(String[] args) {
        String first = "egg", second = "add";
        HashMap<Character, Character> map = new HashMap<>();
        HashSet<Character> used = new HashSet<>();
        boolean valid = first.length() == second.length();
        for (int i = 0; valid && i < first.length(); i++) {
            char from = first.charAt(i), to = second.charAt(i);
            // One source letter must always map to the same target letter.
            if (map.containsKey(from)) {
                if (map.get(from) != to) { valid = false; }
            } else if (used.contains(to)) { valid = false; }
            else { map.put(from, to); used.add(to); }
        }
        System.out.println(valid);
    }
}
