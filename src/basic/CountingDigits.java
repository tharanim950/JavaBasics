package basic;

import java.util.Scanner;

public class CountingDigits {
	public static void main(String []args) {
		
		Scanner input = new Scanner (System.in);
		System.out.println("enter a number");
		
		int number = input.nextInt();
		
		int count = 0;
		
		number = Math.abs(number);
		
		if(number == 0) {
			count =1;
			
		}else {
			
			while (number> 0) {
				number = number/10;
				count++;
				
			}
		}
		
		System.out.println("total number of digits : " + count);
		
		input.close();
	}

}
