package basic;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class FileException {

	public static void main (String[] args ) {
		
		try {
			File file = new File ("file.txt");
			
			Scanner fileReader = new Scanner (file);
			
			System.out.println("File : ");
			
			while(fileReader.hasNextLine()) {
				System.out.println(fileReader.nextLine());
			}
			
			fileReader.close();
			
		}
		
		catch(FileNotFoundException error) {
			System.out.println("Error : File not found");
		}
		
	}
}
