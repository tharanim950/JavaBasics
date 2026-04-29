package basic;

import java.util.Scanner;

public class HotelTariff {
	public static void main (String[] args) {
		
		Scanner input = new Scanner (System.in);
		
		int month = input.nextInt();
		float rentperday = input.nextFloat();
		int days = input.nextInt();
		
		float totaltariff;
		
		switch(month) {
		
		case 4:
		case 5:
		case 6:
		case 11:
		case 12:
			
			rentperday = rentperday + (rentperday * 0.20f);
			break;
			
			default:
				break;
				
			
		}
		
		totaltariff = rentperday * days;
		
		System.out.printf("%.2f", totaltariff);
		
		input.close();
		
	}

}
