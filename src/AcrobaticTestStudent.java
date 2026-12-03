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

public class AcrobaticTestStudent {

	//Check constructor and getters
	@Test
	void testConstructor() {

		Acrobatic acrobatic = new Acrobatic("Mike Bell", 30, 0, "Trapeze Artist");

		assertEquals("Mike Bell", acrobatic.getName());
		assertEquals(30, acrobatic.getAge());
		assertEquals(0, acrobatic.getYearsWorked());
		assertEquals("Trapeze Artist", acrobatic.getJob());
	}

	//=========================================================================================================

	//Check formatted acrobatic info
	@Test
	void testToString() {

		Acrobatic acrobatic = new Acrobatic("Alice Brown", 35, 12, "Fire Breather");
		String expectedInfo = "Name: Alice Brown\nAge: 35\nYears Worked: 12\nJob: Fire Breather";

		assertEquals(expectedInfo, acrobatic.toString());
	}
}