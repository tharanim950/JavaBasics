package basic;

import java.util.Scanner;

public class FactorialNumber {
	public static void main (String [] args) {
		
		Scanner input = new Scanner (System.in);
		
		System.out.println("enter a number");
		int number = input.nextInt();
		
		long factorial = 1;
		
		if(number<0) {
			System.out.println("factorial is not defined for negative numbers");
		}
		
		else {
			
			for (int i=1; i<=number; i++) {
				factorial = factorial *i;
				
			}
			
			System.out.println(number + "! = " + factorial);
			
		}
		
		
		input.close();
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
