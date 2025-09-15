package app.rodistaa.util;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RandomPasswordGenerator {

	private static final String UPPER = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
	private static final String LOWER = "abcdefghijklmnopqrstuvwxyz";
	private static final String DIGITS = "0123456789";
	private static final String SPECIAL = "!@#$%&*()-_=+[]{}<>?/";

	private static final String ALL_CHARS = UPPER + LOWER + DIGITS + SPECIAL;
	private static final SecureRandom RANDOM = new SecureRandom();

	public static String generatePassword(/*int length*/) {
//		if (length < 8) {
//			throw new IllegalArgumentException("Password length must be at least 8 characters.");
//		}

		List<Character> passwordChars = new ArrayList<>();

		// Ensure at least one character from each category
		passwordChars.add(UPPER.charAt(RANDOM.nextInt(UPPER.length())));
		passwordChars.add(LOWER.charAt(RANDOM.nextInt(LOWER.length())));
		passwordChars.add(DIGITS.charAt(RANDOM.nextInt(DIGITS.length())));
		passwordChars.add(SPECIAL.charAt(RANDOM.nextInt(SPECIAL.length())));

		// Fill the remaining characters
		for (int i = 4; i < 10; i++) {
			passwordChars.add(ALL_CHARS.charAt(RANDOM.nextInt(ALL_CHARS.length())));
		}

		// Shuffle to avoid predictable sequences
		Collections.shuffle(passwordChars, RANDOM);

		// Convert to string
		StringBuilder password = new StringBuilder();
		for (char c : passwordChars) {
			password.append(c);
		}

		return password.toString();
	}

}
