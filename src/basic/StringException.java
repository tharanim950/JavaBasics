package basic;

public class StringException {
	public static void main (String [] args) {
		
		String name = "Ram";
		
		try {
			System.out.println(name.charAt(5));
		}
		catch (StringIndexOutOfBoundsException error) {
			System.out.println("error : StringIndexOutOfBoundsException");
		}
	}

}
