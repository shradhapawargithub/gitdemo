package collection_practice;

import java.util.Collections;
import java.util.HashMap;
import java.util.TreeSet;

public class SetSorting {
	
	public static void main(String[] args) {
		
	HashMap<Character,Character> map = new HashMap<Character, Character>();
	
	map.put('A', 'a');
	map.put('S', 's');
	map.put('K', 'k');
	map.put('$', 'c');
	map.put('V', 'v');
	map.put('#', 'b');
	map.put('R', 'r');
	map.put('Z', 'z');
	map.put('@', 'p');
	
	//Sorting for keys
	
	for(char i : map.keySet()) {
		System.out.println(i);
	}
	TreeSet<Character> keys = new TreeSet<Character>();
	
	keys.addAll(map.keySet());
	
	System.out.println("========================");
	
	for(char i : keys) {
		System.out.println(i);
	}
	//reverse order
	TreeSet<Character> reverse_keys = new TreeSet<Character>(Collections.reverseOrder());
	reverse_keys.addAll(map.keySet());
	
	System.out.println("========================");
	for(char i : reverse_keys) {
		System.out.println(i);
	}
	
	}

}
