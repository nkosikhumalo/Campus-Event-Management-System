package util;

import java.util.Scanner;

// helper class to read input from user
public class InputUtil {

	// read a non empty string from user
	public static String readText(Scanner sc, String prompt) {
		String input = "";
		while (input.equals("")) {
			System.out.print(prompt);
			input = sc.nextLine().trim();
			if (input.equals("")) {
				System.out.println("Please enter something, it cannot be blank.");
			}
		}
		return input;
	}

	// read a positive integer from user
	// keeps asking until user types a valid number
	public static int readInt(Scanner sc, String prompt) {
		int number = -1;
		boolean valid = false;
		while (valid == false) {
			System.out.print(prompt);
			String input = sc.nextLine().trim();
			number = ValidationUtil.tryParseInt(input);
			if (number <= 0) {
				System.out.println("Please enter a valid positive number.");
			} else {
				valid = true;
			}
		}
		return number;
	}
}
