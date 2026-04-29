package basic;

import java.util.Scanner;

public class Division {
	
	public static void main (String [ ] args) {
		
		Scanner input = new Scanner (System.in);
		
		try {
			System.out.println("enter the 1st number");
			int n1 = input.nextInt();
			
			System.out.println("enter the 2nd number");
			int n2 = input.nextInt();
			
			int answer = n1/n2;
			
			System.out.println("result : " + answer);
		}
		
		catch (ArithmeticException error) {
			System.out.println("Error : can't divide by 0");
			
		}
			input.close();	
	}

}
