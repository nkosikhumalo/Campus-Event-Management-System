package util;

// this class has helper methods to check if inputs are valid
public class ValidationUtil {

	// check if a string is empty or null
	public static boolean isEmpty(String text) {
		if (text == null) {
			return true;
		}
		if (text.trim().equals("")) {
			return true;
		}
		return false;
	}

	// try to convert string to int, return -1 if it fails
	public static int tryParseInt(String numberText) {
		int result = -1;
		try {
			result = Integer.parseInt(numberText.trim());
		} catch (NumberFormatException e) {
			// not a number
			result = -1;
		}
		return result;
	}

	// check if date looks right dd/mm/yyyy
	public static boolean isValidDate(String dateText) {
		if (isEmpty(dateText)) {
			return false;
		}
		// split by /
		String[] parts = dateText.split("/");
		if (parts.length != 3) {
			return false;
		}
		// check each part is a number
		try {
			int day = Integer.parseInt(parts[0]);
			int month = Integer.parseInt(parts[1]);
			int year = Integer.parseInt(parts[2]);

			if (day < 1 || day > 31) {
				return false;
			}
			if (month < 1 || month > 12) {
				return false;
			}
			if (year < 2000) {
				return false;
			}
		} catch (NumberFormatException e) {
			return false;
		}
		return true;
	}

	// check if time looks right HH:mm
	public static boolean isValidTime(String timeText) {
		if (isEmpty(timeText)) {
			return false;
		}
		String[] parts = timeText.split(":");
		if (parts.length != 2) {
			return false;
		}
		try {
			int hours = Integer.parseInt(parts[0]);
			int minutes = Integer.parseInt(parts[1]);
			if (hours < 0 || hours > 23) {
				return false;
			}
			if (minutes < 0 || minutes > 59) {
				return false;
			}
		} catch (NumberFormatException e) {
			return false;
		}
		return true;
	}
}
