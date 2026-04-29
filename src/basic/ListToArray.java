package basic;

import java.util.ArrayList;

public class ListToArray {
	public static void main (String[] args) {
		ArrayList list = new ArrayList ();
		
		list.add("Mango");
		list.add("Apple");
		list.add("kiwi");
		
		Object[] array = list.toArray();
		
		for(int i=0; i<array.length; i++) {
			System.out.println(array[i]);
		}
		
	}

}
