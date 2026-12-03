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

public class Horse implements Animal {

	private String name;
	private int age;
	private String species;
	private String color;

	//Create horse
	public Horse(String name, int age, String species, String color) {
		
		this.name = name;
		this.age = age;
		this.species = species;
		this.color = color;
	}

	//=========================================================================================================

	//Show horse movement
	@Override
	public void move() {
		
		System.out.println(name + " gallops.");
	}

	//=========================================================================================================

	//Show horse sound
	@Override
	public void makeSound() {
		
		System.out.println(name + " neighs.");
	}

	//=========================================================================================================

	//Get horse name
	@Override
	public String getName() {
		
		return name;
	}

	//=========================================================================================================

	//Get horse age
	@Override
	public int getAge() {
		
		return age;
	}

	//=========================================================================================================

	//Compare horses
	@Override
	public boolean equals(Object object) {
		
		if (this == object) {
			
			return true;
		}

		if (object == null || getClass() != object.getClass()) {
			
			return false;
		}

		Horse otherHorse = (Horse) object;

		return age == otherHorse.age
				&& Objects.equals(name, otherHorse.name)
				&& Objects.equals(species, otherHorse.species)
				&& Objects.equals(color, otherHorse.color);
	}

	//=========================================================================================================

	//Use same fields as equals
	@Override
	public int hashCode() {
		
		return Objects.hash(name, age, species, color);
	}

	//=========================================================================================================

	//Format horse info
	@Override
	public String toString() {
		
		return String.format("Horse\nName: %s\nAge: %d\nSpecies: %s\nColor: %s",
				name, age, species, color);
	}
}