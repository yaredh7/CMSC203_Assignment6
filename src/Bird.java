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

import java.util.Objects;

public class Bird implements Animal {

	private String name;
	private int age;
	private String species;
	private String color;

	//Create bird
	public Bird(String name, int age, String species, String color) {
		this.name = name;
		this.age = age;
		this.species = species;
		this.color = color;
	}

	//=========================================================================================================

	//Show bird movement
	@Override
	public void move() {
		
		System.out.println(name + " flies.");
	}

	//=========================================================================================================

	//Show bird sound
	@Override
	public void makeSound() {
		
		System.out.println(name + " chirps.");
	}

	//=========================================================================================================

	//Get bird name
	@Override
	public String getName() {
		
		return name;
	}

	//=========================================================================================================

	//Get bird age
	@Override
	public int getAge() {
		
		return age;
	}

	//=========================================================================================================

	//Compare birds
	@Override
	public boolean equals(Object object) {
		
		if (this == object) {
			return true;
		}

		if (object == null || getClass() != object.getClass()) {
			return false;
		}

		Bird otherBird = (Bird) object;

		return age == otherBird.age
				&& Objects.equals(name, otherBird.name)
				&& Objects.equals(species, otherBird.species)
				&& Objects.equals(color, otherBird.color);
	}

	//=========================================================================================================

	//Uses same fields as equals
	@Override
	public int hashCode() {
		
		return Objects.hash(name, age, species, color);
	}

	//=========================================================================================================

	//Format bird info
	@Override
	public String toString() {
		
		return String.format("Bird\nName: %s\nAge: %d\nSpecies: %s\nColor: %s",
				name, age, species, color);
	}
}