package firstJavaProgram;

import java.lang.reflect.Array;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Arrays;

public class MapsAndHashMaps {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// **************************************************
		// First lesson on maps
		// **************************************************
//		Map<String, Integer> map = new HashMap<>(); // Unsorted 
//		Map<String, Integer> map = new TreeMap<>(); // Sorted map
//		Map<String, Integer> map = new LinkedHashMap<>(); //
//		map.put("Tim", 5);
//		map.put("Joey", 7);
//		map.put("Jill", 10);
//
//		boolean first = map.containsValue(10);
//		boolean second = map.containsKey("Tim");
//
//		int third = map.get("Tim");
//
//		System.out.println(first + " \n" + second + " " + " \n" + third);
//
//		map.remove("Tim");
//		System.out.println(map);
//
//		map.put("Saumitra", 100);
//
//		System.out.println(map);
//
//		map.clear();
//		System.out.println(map);

		// **************************************************
		// Second lesson on maps
		// **************************************************

//		Map map = new HashMap();
//		String str = "Hello my name is Saumitra Kulkarni, I live in Pune";
//
//		System.out.println(str.toCharArray()); // This is actually an array.
//
//		for (char x : str.toCharArray()) {
//
//			if (map.containsKey(x)) {
//				int old = (int) map.get(x);
//				map.put(x, old + 1);
//			} else {
//				map.put(x, 1);
//
//			}
//
//		}
//		System.out.println(map);

		// Removing spaces
		// Keep in mind this map is char now.
//
//		map.remove(' ');
//		System.out.println(map);

		// **************************************************
		// Third lesson on maps
		// **************************************************

		int[] x = { 10, 9, 7, 6, 2, 3, 1, 4, 8 };

		Arrays.sort(x, 1, 5); // Limited sorting
		
		
		for(int i : x) {
			System.out.println(i + " , ");
		}
		

	}

}
