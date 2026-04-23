package util;

// this util helps encode and decode text so the pipe symbol doesnt break the save file
public class TextCodecUtil {

	// replace special characters before saving
	public static String encode(String text) {
		String result = text;
		result = result.replace("|", "[PIPE]");
		result = result.replace(",", "[COMMA]");
		return result;
	}

	// put the characters back when loading
	public static String decode(String text) {
		String result = text;
		result = result.replace("[PIPE]", "|");
		result = result.replace("[COMMA]", ",");
		return result;
	}
}
