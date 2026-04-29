package basic;

public class ArrayException {
	
	public static void main (String [] args) {
		
		int[] n1 = {9, 5, 8 };
		
		try {
			System.out.println(n1[9]);
		}
		catch (ArrayIndexOutOfBoundsException error) {
			System.out.println("error : ArrayIndexOutOfBoundsException");
		}
	}

}
