package basic;

import java.util.Scanner;

public class SeniorCitizen {
	public static void main (String [] args) {
		
		Scanner input = new Scanner (System.in);
		
		System.out.println("enter the age");
		int age = input.nextInt();
		
		if(age > 60) {
			System.out.println("the person is a senior citizen");
		}else if(age<60) {
			System.out.println("the person is not a senior citizen");
			
		}else {
			System.out.println("please enter a valid age");
		}
		
		input.close();
	}

}
