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

		Map<Character, Map<String, Integer>> auxillaryMap = new HashMap<>();    //{ch1: {sc11: 1, sc12: 0} , ch2: ...{}}
		//creates a dict where the key is the character and vlue is another dict that the number of times a string with that character was mapped

		for (Map<Character, Set<String>> map: mapsList) { //put the correct maps in auxmap
			for (Character ch: map.keySet()) {
				auxillaryMap.putIfAbsent(ch, new HashMap<>());
				Map<String, Integer> curr_ch_aux_map= auxillaryMap.get(ch);
				for (String string: map.get(ch)) {
					if (curr_ch_aux_map.containsKey(string)) {
						curr_ch_aux_map.put(string, curr_ch_aux_map.get(string) +1);
					}else{
						curr_ch_aux_map.put(string, 1);
					}
				}
			}
		}

		Map<Character, Integer> result = new HashMap<Character,Integer>();
		for (Character character: auxillaryMap.keySet()) {
			int max_sum = 0;
			for (int sum: auxillaryMap.get(character).values()) {
				if (sum > max_sum) {
					max_sum = sum;
				}
			}
			result.put(character, max_sum);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		Comparator<Integer> compare = (n1,n2) -> Double.compare(Math.cos(n1%p), Math.cos(n2%p));
		List<Integer> copyOfList = new ArrayList<>(lst);
		copyOfList.sort(compare);
		return copyOfList;
	}
}
