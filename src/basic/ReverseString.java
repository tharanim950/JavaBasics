package basic;

import java.util.Scanner;

public class ReverseString {
	public static void main (String [] args) {
		
		Scanner input = new Scanner (System.in);
		System.out.println("enter a message");
		
		String word = input.nextLine();
		
		String reverse = "";
		
		for (int i = word.length() - 1; i>=0; i--) {
			reverse = reverse + word.charAt(i);
			
		}
		
		System.out.println("reversed message : " + reverse);
		
		input.close();
	}
	

}
