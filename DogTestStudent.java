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
import static org.junit.jupiter.api.Assertions.assertNotSame;

import org.junit.jupiter.api.Test;

public class DogTestStudent {

	//Check constructor and getters
	@Test
	void testConstructor() {

		Dog dog = new Dog("Buddy", 0, "Labrador", "Brown");

		assertEquals("Buddy", dog.getName());
		assertEquals(0, dog.getAge());
	}

	//=========================================================================================================

	//Check equal and different dogs
	@Test
	void testEquals() {

		Dog dog = new Dog("Buddy", 5, "Labrador", "Brown");
		Dog sameDog = new Dog("Buddy", 5, "Labrador", "Brown");
		Dog differentDog = new Dog("Buddy", 5, "Poodle", "Brown");

		assertEquals(dog, sameDog);
		assertEquals(dog.hashCode(), sameDog.hashCode());
		assertNotEquals(dog, differentDog);
	}

	//=========================================================================================================

	//Check cloned dog
	@Test
	void testClone() {

		Dog dog = new Dog("Buddy", 5, "Labrador", "Brown");
		Dog copy = dog.clone();

		assertEquals(dog, copy);
		assertNotSame(dog, copy);
	}

	//=========================================================================================================

	//Check formatted dog info
	@Test
	void testToString() {

		Dog dog = new Dog("Buddy", 5, "Labrador", "Brown");
		String expectedInfo = "Dog\nName: Buddy\nAge: 5\nSpecies: Labrador\nColor: Brown";

		assertEquals(expectedInfo, dog.toString());
	}
}