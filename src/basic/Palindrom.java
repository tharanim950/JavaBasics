package basic;

import java.util.Scanner;

public class Palindrom {
	public static void main (String [] args) {
		
		Scanner input = new Scanner (System.in);
		
		System.out.println("enter a word");
		
		String word = input.nextLine();
		
		String reverse = "";
		
		for(int i = word.length() -1; i>=0; i--) {
			reverse = reverse + word.charAt(i);
			
		}
		
		
		if(word.equals(reverse)) {
			System.out.println("the word is Palindrome");
		}else {
			System.out.println("the word is not Palindrome");
		}
		
		input.close();
	}

}
