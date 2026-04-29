package basic;

import java.util.Scanner;

public class Sum {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		int a, b, c, d;
		
		System.out.println("enter value of a:");
		a=input.nextInt();
		
		System.out.println("enter value of b:");
		b=input.nextInt();
		
		System.out.println("enter value of c:");
		c=input.nextInt();
		
		System.out.println("enter value of d:");
		d=input.nextInt();
		
		if( (a+b) > (c+d)) {
			System.out.println("the sum of a and b is greater");
			
		}
		else {
			System.out.println("the sum of c and d is greater");
		}
		
		input.close();
	}

}
