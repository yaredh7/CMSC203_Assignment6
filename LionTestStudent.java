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
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.jupiter.api.Test;

public class LionTestStudent {

	//Check constructor and getters
	@Test
	void testConstructor() {

		Lion lion = new Lion("Simba", 0, "Panthera leo", "Golden");

		assertEquals("Simba", lion.getName());
		assertEquals(0, lion.getAge());
	}

	//=========================================================================================================

	//Check equal lions
	@Test
	void testEqualLions() {

		Lion firstLion = new Lion("Simba", 6, "Panthera leo", "Golden");
		Lion secondLion = new Lion("Simba", 6, "Panthera leo", "Golden");

		assertEquals(firstLion, secondLion);
		assertEquals(firstLion.hashCode(), secondLion.hashCode());
	}

	//=========================================================================================================

	//Check lions with different names
	@Test
	void testDifferentNames() {

		Lion firstLion = new Lion("Simba", 6, "Panthera leo", "Golden");
		Lion secondLion = new Lion("Nala", 6, "Panthera leo", "Golden");

		assertNotEquals(firstLion, secondLion);
	}

	//=========================================================================================================

	//Check formatted lion info
	@Test
	void testToString() {

		Lion lion = new Lion("Simba", 6, "Panthera leo", "Golden");
		String expectedInfo = "Lion\nName: Simba\nAge: 6\nSpecies: Panthera leo\nColor: Golden";

		assertEquals(expectedInfo, lion.toString());
	}
}