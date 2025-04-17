package com.yaksha.assignment;

import java.io.File;
import java.io.IOException;

public class ThrowKeyword {

	public static void main(String[] args) {
		// Task 1: Implement Throw Keyword for ArithmeticException
		try {
			int result = divideNumbers(10, 0); // This will throw ArithmeticException
		} catch (ArithmeticException e) {
			System.out.println("Exception caught: " + e.getMessage());
		}

		// Task 2: Implement Throw Keyword for Custom Exception (FileNotFoundException)
		try {
			checkFileExistence("non_existent_file.txt");
		} catch (IOException e) {
			System.out.println("Exception caught: " + e.getMessage());
		}
	}

	// Method to divide numbers and throw ArithmeticException for division by zero
	public static int divideNumbers(int a, int b) {
		if (b == 0) {
			throw new ArithmeticException("Cannot divide by zero.");
		}
		return a / b;
	}

	// Method to check if file exists, if not throws IOException
	public static void checkFileExistence(String fileName) throws IOException {
		File file = new File(fileName);
		if (!file.exists()) {
			throw new IOException("File not found: " + fileName);
		}
	}
}
