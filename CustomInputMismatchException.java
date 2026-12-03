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

import java.util.InputMismatchException;

public class CustomInputMismatchException extends InputMismatchException {

	private static final long serialVersionUID = 1L;

	
	//Pass error message to parent
	public CustomInputMismatchException(String message) {
		
		super(message);
	}
}