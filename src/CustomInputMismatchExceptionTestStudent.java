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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.InputMismatchException;

import org.junit.jupiter.api.Test;

public class CustomInputMismatchExceptionTestStudent {

	//Check stored error message
	@Test
	void testErrorMessage() {

		CustomInputMismatchException error =
				new CustomInputMismatchException("Enter a whole number.");

		assertEquals("Enter a whole number.", error.getMessage());
	}

	//=========================================================================================================

	//Check parent exception type
	@Test
	void testParentExceptionType() {

		assertThrows(InputMismatchException.class, () -> {

			throw new CustomInputMismatchException("Invalid input.");
		});
	}
}