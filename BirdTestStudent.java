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

public class BirdTestStudent {

	//Check constructor and getters
	@Test
	void testConstructor() {

		Bird bird = new Bird("Tweety", 0, "Canary", "Yellow");

		assertEquals("Tweety", bird.getName());
		assertEquals(0, bird.getAge());
	}

	//=========================================================================================================

	//Check equal birds
	@Test
	void testEqualBirds() {

		Bird firstBird = new Bird("Tweety", 2, "Canary", "Yellow");
		Bird secondBird = new Bird("Tweety", 2, "Canary", "Yellow");

		assertEquals(firstBird, secondBird);
		assertEquals(firstBird.hashCode(), secondBird.hashCode());
	}

	//=========================================================================================================

	//Check different birds
	@Test
	void testDifferentBirds() {

		Bird firstBird = new Bird("Tweety", 2, "Canary", "Yellow");
		Bird secondBird = new Bird("Tweety", 2, "Canary", "White");

		assertNotEquals(firstBird, secondBird);
	}

	//=========================================================================================================

	//Check formatted bird info
	@Test
	void testToString() {

		Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");
		String expectedInfo = "Bird\nName: Tweety\nAge: 2\nSpecies: Canary\nColor: Yellow";

		assertEquals(expectedInfo, bird.toString());
	}
}