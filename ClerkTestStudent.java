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

import org.junit.jupiter.api.Test;

public class ClerkTestStudent {

	//Check constructor and getters
	@Test
	void testConstructor() {

		Clerk clerk = new Clerk("Jordan Lee", 19, 0, "Cashier");

		assertEquals("Jordan Lee", clerk.getName());
		assertEquals(19, clerk.getAge());
		assertEquals(0, clerk.getYearsWorked());
		assertEquals("Cashier", clerk.getJob());
	}

	//=========================================================================================================

	//Check formatted clerk info
	@Test
	void testToString() {

		Clerk clerk = new Clerk("Jordan Lee", 24, 5, "Office Manager");
		String expectedInfo = "Name: Jordan Lee\nAge: 24\nYears Worked: 5\nJob: Office Manager";

		assertEquals(expectedInfo, clerk.toString());
	}
}