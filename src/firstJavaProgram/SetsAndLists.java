package firstJavaProgram;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.TreeSet;

public class SetsAndLists {

	// We will study Sets here
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//
////		Set<Integer> set = new HashSet<Integer>(); // Hash sets are not ordered
////		Set<Integer> set = new TreeSet<Integer>(); // Tree sets are ordered
//		Set<Integer> set = new LinkedHashSet<Integer>(); // Faster in some operations but not ordered
//		set.add(5);
//		set.add(7);
//		set.add(5);
//		set.add(9);
//		set.add(-8);
//		System.out.println(set);
//
//		set.remove(5);
//
//		boolean doesMySetContainValue = set.contains(5);
//		int sizeOfMySet = set.size();
//
//		System.out.println(doesMySetContainValue);
//		System.out.println(sizeOfMySet);
//
//	}

	// Let's look at Lists
	public static void main(String[] args) {

//		ArrayList<Integer> array = new ArrayList<Integer>(); // Lists are slower can change size etc etc
		LinkedList<Integer> array = new LinkedList<Integer>(); // These are faster
		array.add(1);
		array.add(2);
		array.add(3);
		array.add(4);
		array.add(5);
		array.add(6);

		// get element at index 0 and set it to something else
		// array.get(Index) ; array.set(0, 5)
		// get size -- array.size
		// array.sublist(1,3) -- Get values from certain index limit not including upper
		// limit

		int get = array.get(0);
		int set = array.set(0, 10);
		int size = array.size();
		List<Integer> sublist = array.subList(0, 3);

		System.out.println(get + "\n" + size + "\n" + sublist);

	}
}
