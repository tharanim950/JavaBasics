package basic;

import java.util.Scanner;

public class XPattern {
	public static void main (String[] args) {
		
		Scanner input = new Scanner (System.in);
		
		System.out.println("enter a number");
		
		int n = input.nextInt();
		
		for (int i=0; i < n; i++) {
			
			for(int j=0; j < n; j++) {
				
				if(j==i || j == n -1 - i) {
					System.out.print("*");
					
				} else {
					System.out.print(" ");
				}
				
				
			}
			
			System.out.println();
		}
		
		input.close();
	}

}
