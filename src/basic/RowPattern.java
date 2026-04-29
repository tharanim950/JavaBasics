package basic;

import java.util.Scanner;

public class RowPattern {
	public static void main (String[] args) {
		
		Scanner input = new Scanner (System.in);
		System.out.println("enter the number of rows");
		
		int row = input.nextInt();
		
		int number = 1;
		
		for (int i =1; i<=row; i++) {
			
			for (int j=1; j<=i; j++) {
				System.out.print(number + " ");
				
				number ++;
				
			}
			
			System.out.println();
		}
		
		input.close();
	}

}
