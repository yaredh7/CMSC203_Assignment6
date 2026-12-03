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

public class HorseTestStudent {

	//Check constructor and getters
	@Test
	void testConstructor() {

		Horse horse = new Horse("Spirit", 0, "Mustang", "Brown");

		assertEquals("Spirit", horse.getName());
		assertEquals(0, horse.getAge());
	}

	//=========================================================================================================

	//Check equal horses
	@Test
	void testEqualHorses() {

		Horse firstHorse = new Horse("Spirit", 4, "Mustang", "Brown");
		Horse secondHorse = new Horse("Spirit", 4, "Mustang", "Brown");

		assertEquals(firstHorse, secondHorse);
		assertEquals(firstHorse.hashCode(), secondHorse.hashCode());
	}

	//=========================================================================================================

	//Check horses with different ages
	@Test
	void testDifferentAges() {

		Horse firstHorse = new Horse("Spirit", 4, "Mustang", "Brown");
		Horse secondHorse = new Horse("Spirit", 5, "Mustang", "Brown");

		assertNotEquals(firstHorse, secondHorse);
	}

	//=========================================================================================================

	//Check formatted horse info
	@Test
	void testToString() {

		Horse horse = new Horse("Spirit", 4, "Mustang", "Brown");
		String expectedInfo = "Horse\nName: Spirit\nAge: 4\nSpecies: Mustang\nColor: Brown";

		assertEquals(expectedInfo, horse.toString());
	}
}