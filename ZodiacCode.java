// Name: Jacob Hopkins

import java.util.Scanner;

public class ZodiacCode {
	public static void main(String[] args) {
		Scanner input =  new Scanner(System.in);
		
		
		// Asks the user to input birthday
		System.out.println("Want to know your Zodiac Sign? Enter your birthday month then day, both as numbers.");
		
		int month = input.nextInt(); 
		int day = input.nextInt();
		
		if (month < 1 || month > 12) {
			System.out.print("Invalid Month");
			return;
		}
		
		
		// Checks if month entered is valid
		boolean validDay = true;
		
		if (month == 4 || month == 6 || month == 9 || month == 11) {
			if (day < 1 || day > 30) validDay = false;
		} else if (month == 2) {
			if (day < 1 || day > 29) validDay = false;
		} else {
			if (day < 1 || day > 31) validDay = false;		
		}
	
	
		// Says if the day entered is invalid
		if (!validDay) {
			System.out.println("Invalid Day");
			return;
	}	
		
		// Determines zodiac sign
		String zodiac = " ";
		
		if ((month == 3 && day >= 21) || (month == 4 && day <=19))
			zodiac = "Aries";
		else if ((month == 4 && day >= 20) || (month == 5 && day <= 20))
			zodiac = "Taurus";
		else if ((month == 5 && day >= 21) || (month == 6 && day <= 20))
			zodiac = "Gemini";
		else if ((month == 6 && day >= 21) || (month == 7 && day <= 22))
			zodiac = "Cancer";
		else if ((month == 7 && day >= 23) || (month == 8 && day <= 22))
			zodiac = "Leo";
		else if ((month == 8 && day >= 23) || (month == 9 && day <= 22))
			zodiac = "Virgo";
		else if ((month == 9 && day >= 23) || (month == 10 && day <=22))
			zodiac = "Libra";
		else if ((month == 10 && day >= 23) || (month == 11 && day <= 21))
			zodiac = "Scorpio";
		else if ((month == 11 && day >= 22) || (month == 12 && day <=21))
			zodiac = "Sagittarius";
		else if ((month == 12 && day >= 22) || (month == 1 && day <= 19))
			zodiac = "Capricorn";
		else if ((month == 1 && day >= 20) || (month == 2 && day <= 18))
			zodiac = "Aquarius";
		else if ((month == 2 && day >= 19) || (month == 3 && day <= 20))
			zodiac = "Pisces";
		
		
		// Prints out users zodiac sign
		System.out.println("You are a " + zodiac);
			
	}
}