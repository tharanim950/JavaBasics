package basic;

import java.util.Scanner;

public class CheckingPrime {
	public static void main (String[]  args) {
		
		Scanner input = new Scanner(System.in);
		System.out.println("enter a number");
		
		int number = input.nextInt();
		
		boolean prime = true;
		
		if(number<=1) {
			prime= false;
			
			
		}
		else {
			for(int i=2; i<=Math.sqrt(number); i++) {
				if(number % i == 0 ) {
					prime = false;
					break;
					
				}
				
			}
		}
		
		
		if(prime) {
			System.out.println("its a prime number");
		}else {
			System.out.println("its not a prime number");
		}
		
		input.close();
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
