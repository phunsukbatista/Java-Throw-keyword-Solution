package testutils;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.stmt.ThrowStmt;

public class AutoGrader {

	// Test if the code correctly implements the throw keyword
	public boolean testThrowKeyword(String filePath) throws IOException {
		System.out.println("Starting testThrowKeyword with file: " + filePath);

		File participantFile = new File(filePath); // Path to participant's file
		if (!participantFile.exists()) {
			System.out.println("File does not exist at path: " + filePath);
			return false;
		}

		FileInputStream fileInputStream = new FileInputStream(participantFile);
		JavaParser javaParser = new JavaParser();
		CompilationUnit cu;
		try {
			cu = javaParser.parse(fileInputStream).getResult()
					.orElseThrow(() -> new IOException("Failed to parse the Java file"));
		} catch (IOException e) {
			System.out.println("Error parsing the file: " + e.getMessage());
			throw e;
		}

		System.out.println("Parsed the Java file successfully.");

		// Flags to check presence and correct usage of the throw keyword
		boolean hasMainMethod = false;
		boolean threwArithmeticException = false;
		boolean threwIOException = false;

		// Check for method declarations
		for (MethodDeclaration method : cu.findAll(MethodDeclaration.class)) {
			String methodName = method.getNameAsString();
			// Check for the presence of the main method
			if (methodName.equals("main")) {
				hasMainMethod = true;
			}
		}

		// Check for throw statements in methods
		for (ThrowStmt throwStmt : cu.findAll(ThrowStmt.class)) {
			if (throwStmt.getExpression().toString().contains("ArithmeticException")) {
				threwArithmeticException = true;
			}
			if (throwStmt.getExpression().toString().contains("IOException")) {
				threwIOException = true;
			}
		}

		// Log method presence and throw statement usage
		System.out.println("Method 'main' is " + (hasMainMethod ? "present" : "NOT present"));
		System.out.println(
				"Throw statement for ArithmeticException is " + (threwArithmeticException ? "present" : "NOT present"));
		System.out.println("Throw statement for IOException is " + (threwIOException ? "present" : "NOT present"));

		// Final result - both throw statements should be present
		boolean result = hasMainMethod && threwArithmeticException && threwIOException;

		System.out.println("Test result: " + result);
		return result;
	}
}
