package basic;

import java.util.ArrayList;

public class RemoveArrayList {
	public static void main (String [] args) {
		
		ArrayList names = new ArrayList();
		
		names.add("Ram");
		names.add("Sita");
		names.add("Guru");
		names.add("Ravi");
		
		System.out.println("before removing the elements");
		System.out.println(names);
		
		names.clear();
		
		System.out.println("after removing the elements");
		System.out.println(names);
		
	}

}
