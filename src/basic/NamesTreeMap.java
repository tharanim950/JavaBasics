package basic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.TreeMap;

public class NamesTreeMap {
	public static void main (String [] args) {
		TreeMap<Integer, String> employees = new TreeMap<>();
		
		employees.put(21, "Ram");
		employees.put(22, "Sita");
		employees.put(23, "Dev");
		employees.put(24, "Bob");
		employees.put(25, "Will");
		
		
		ArrayList names = new ArrayList(employees.values());
		
		Collections.sort(names);
		
		System.out.println("Names in alphabatical order");
		
		Iterator it = names.iterator();
		while(it.hasNext()) {
		System.out.println(it.next());
		}
			
		
	}

}
