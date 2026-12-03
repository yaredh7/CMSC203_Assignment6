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

public class ArenaTestStudent {

	//Check starting arena values
	@Test
	void testConstructor() {

		Arena arena = new Arena("Blue", 100.0, 50.0);

		assertEquals("Blue", arena.getColor());
		assertEquals(100.0, arena.getLength(), 0.001);
		assertEquals(50.0, arena.getWidth(), 0.001);
		assertEquals("Arena", arena.getBuildingType());
	}

	//=========================================================================================================

	//Check updated arena values
	@Test
	void testSetters() {

		Arena arena = new Arena("Blue", 100.0, 50.0);

		arena.setSize(120.5, 60.25);
		arena.setColor("Red");
		arena.setBuildingType("Practice Arena");

		assertEquals(120.5, arena.getLength(), 0.001);
		assertEquals(60.25, arena.getWidth(), 0.001);
		assertEquals("Red", arena.getColor());
		assertEquals("Practice Arena", arena.getBuildingType());
	}

	//=========================================================================================================

	//Check formatted arena info
	@Test
	void testToString() {

		Arena arena = new Arena("Blue", 100.0, 50.0);
		String expectedInfo = "Building Type: Arena\nColor: Blue\nLength: 100.00\nWidth: 50.00";

		assertEquals(expectedInfo, arena.toString());
	}
}