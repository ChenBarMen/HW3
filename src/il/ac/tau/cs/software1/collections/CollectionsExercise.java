package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		Map<Character, Integer> result = new HashMap<>();

		for (Map<Character, Set<String>> dictionary : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : dictionary.entrySet()) {
				Character key = entry.getKey();
				Map<String, Integer> frequencies = counts.computeIfAbsent(key, k -> new HashMap<>());
				int maxCount = result.getOrDefault(key, 0);
				for (String word : entry.getValue()) {
					int count = frequencies.merge(word, 1, Integer::sum);
					maxCount = Math.max(maxCount, count);
				}
				result.put(key, maxCount);
			}
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> sorted = new ArrayList<>(lst);
		Comparator<Integer> comparator = (a, b) -> Double.compare(Math.cos(a % p), Math.cos(b % p));
		Collections.sort(sorted, comparator);
		return sorted;
	}
}
