package basic;

import java.util.Scanner;

public class SwappingNumbers {
	
	public static void main (String[] args) {
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("enter a number");
		
		int number1 = input.nextInt();
		
		System.out.println("enter the 2nd number" );
		int number2 = input.nextInt();
		
		int temp = number1;
		number1 = number2;
		number2=temp;
		
		System.out.println("number 1 is " + number1);
		System.out.println("number 2 is " + number2);
		
		input.close();
		
		
		
		
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
