package basic;

import java.util.Scanner;

class InvalidAgeException extends Exception {
		
		InvalidAgeException (String message) {
			super(message);
		}
	}
	
	public class CustomException {
		static void CheckAge(int age) throws InvalidAgeException {
			
			if(age <18) {
				throw new InvalidAgeException ("Age must be 18 or above");
			}else {
				System.out.println("Valid Age");
			}
		}
		
		public static void main (String [] args) {
			
			Scanner input = new Scanner (System.in);
			
			try {
				System.out.println("enter the age");
				int age = input.nextInt();
				CheckAge(age);
			}
			catch (InvalidAgeException error) {
				System.out.println("error : " + error.getMessage());
				
			}
			input.close();
		}

}
