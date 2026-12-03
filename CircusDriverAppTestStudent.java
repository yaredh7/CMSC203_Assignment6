/*
 * Class: CMSC203 
 * Instructor: Professor.Agyun
 * Description: (Give a brief description for each Class)
 * Due: 12/6/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming assignment 
 * independently. I have not copied the code from a student or   
 * any source. I have not given my code to any student.
 * Print your Name here: Yared Hailegebriel
 */

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.jupiter.api.Test;

public class CircusDriverAppTestStudent {

	//Check invalid menu input
	@Test
	void testInvalidMenuInput() {

		String output = runMenu("abc\n11\n");

		assertTrue(output.contains("Invalid input. Enter a whole number."));
		assertTrue(output.contains("Goodbye!"));
	}

	//=========================================================================================================

	//Check two ticket groups
	@Test
	void testGenerateTickets() {

		String input = "4\n20\n"
				+ "1\n1\n3\n2\ny\n"
				+ "6\n3\n2\n1\nn\n"
				+ "11\n";

		String output = runMenu(input);

		assertTrue(output.contains("2 child ticket(s): $30.78"));
		assertTrue(output.contains("1 adult ticket(s): $40.00"));
		assertTrue(output.contains("Final Total Amount: $70.78"));
	}

	//=========================================================================================================

	//Check adding and finding an animal
	@Test
	void testAddAndSearchAnimal() {

		String input = "1\n1\nBuddy\n5\nLabrador\nBrown\n10\nbuddy\n11\n";
		String output = runMenu(input);

		assertTrue(output.contains("Animal added."));
		assertTrue(output.contains("Buddy barks."));
		assertTrue(output.contains("Animal found:"));
		assertTrue(output.contains("Name: Buddy"));
	}

	//=========================================================================================================

	//Run menu and capture output
	private String runMenu(String input) {

		InputStream originalInput = System.in;
		PrintStream originalOutput = System.out;
		ByteArrayOutputStream output = new ByteArrayOutputStream();

		try (PrintStream testOutput = new PrintStream(output, true, StandardCharsets.UTF_8)) {

			System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
			System.setOut(testOutput);

			CircusDriverApp.main(new String[0]);

			return output.toString(StandardCharsets.UTF_8);
		} finally {

			System.setIn(originalInput);
			System.setOut(originalOutput);
		}
	}
}