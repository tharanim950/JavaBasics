package basic;

import java.util.Scanner;

public class LargestNumber {
	public static void main (String [] args) {
		
		Scanner input = new Scanner (System.in);
		
		System.out.println("enter 3 numbers");
		
		int n1 = input.nextInt();
		int n2 = input.nextInt();
		int n3 = input.nextInt();
		
		int largest;
		
		if(n1 >= n2 && n1 >= n3){
			largest = n1;
		}
		
		else if (n2 >= n1 && n2 >= n3) {
			largest = n2;
			
		} 
		else {
			largest = n3;
		}
		
		System.out.println(largest);
		
		input.close();
	}

}
