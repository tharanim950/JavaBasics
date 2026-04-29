package basic;

import java.util.Scanner;

public class PrintingString {
	public static void main (String[] args) {
		
		Scanner input = new Scanner(System.in);
				
		System.out.println("enter a message");
		
		String message = input.nextLine();
		
		for(int i=1; i<=10; i++) {
			System.out.println(message);
		}
		
		
		
		input.close();
		
		
		
		
		
		
	}
	
	
	
	
	
	
	

}
