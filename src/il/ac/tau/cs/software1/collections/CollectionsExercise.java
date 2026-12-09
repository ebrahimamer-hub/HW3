package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Collections;
import java.util.Comparator;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		Map<Character,  Integer> result = new HashMap<>();
		for (Map<Character, Set<String>> map : mapsList) {
			for (Character c : map.keySet()) {
				if(!counts.containsKey(c)){
					counts.put(c, new HashMap<>());
					result.put(c, 0);
				}
				Map<String, Integer> innerMap = counts.get(c);
				for (String s : map.get(c)) {
					int count = innerMap.getOrDefault(s, 0) +1;
					innerMap.put(s, count);
					result.put(c, Math.max(result.get(c), count));
				}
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
	 List<Integer> result = new ArrayList<>(lst);
	Comparator<Integer> comparator = new Comparator <Integer>() {
		
		@Override
		public int compare(Integer a, Integer b){
			double cosA = Math.cos( a % p);
			double cosB = Math.cos( b % p);
			return Double.compare(cosA, cosB);
		}
			
	};
	Collections.sort(result, comparator);
		return result;
	}
}

