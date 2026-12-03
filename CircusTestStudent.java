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
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class CircusTestStudent {

	//Check empty lists
	@Test
	void testEmptyCircus() {

		Circus circus = new Circus();

		circus.sortAnimalsByAge();
		circus.sortAnimalsByName();

		assertTrue(circus.getAnimals().isEmpty());
	}

	//=========================================================================================================

	//Check adding animals
	@Test
	void testAddAnimal() {

		Circus circus = new Circus();
		Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");

		circus.addAnimal(bird);

		assertEquals(1, circus.getAnimals().size());
		assertSame(bird, circus.getAnimals().get(0));
	}

	//=========================================================================================================

	//Check sorting by age
	@Test
	void testSortAnimalsByAge() {

		Circus circus = new Circus();
		Dog dog = new Dog("Buddy", 5, "Labrador", "Brown");
		Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");

		circus.addAnimal(dog);
		circus.addAnimal(bird);
		circus.sortAnimalsByAge();

		assertSame(bird, circus.getAnimals().get(0));
		assertSame(dog, circus.getAnimals().get(1));
	}

	//=========================================================================================================

	//Check sorting by name
	@Test
	void testSortAnimalsByName() {

		Circus circus = new Circus();
		Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");
		Dog dog = new Dog("buddy", 5, "Labrador", "Brown");

		circus.addAnimal(bird);
		circus.addAnimal(dog);
		circus.sortAnimalsByName();

		assertSame(dog, circus.getAnimals().get(0));
		assertSame(bird, circus.getAnimals().get(1));
	}

	//=========================================================================================================

	//Check matching and missing names
	@Test
	void testSearchAnimalByName() {

		Circus circus = new Circus();
		Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");

		circus.addAnimal(bird);

		assertSame(bird, circus.searchAnimalByName("tweety"));
		assertNull(circus.searchAnimalByName("Simba"));
	}
}