package basic;

import java.util.Scanner;

public class EvenNumber {
	public static void main(String[] args) { 

		Scanner input = new Scanner(System.in);
		 
		
		
		System.out.println("enter a number");
		int number = input.nextInt();
		
		if(number % 2 == 0) {
		 
			System.out.println("the number is even");
		}else {
			
			
			System.out.println("the number is odd");
		}
		
		input.close();

    } 


		
		
}
