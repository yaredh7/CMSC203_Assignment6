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

public class Dog implements Animal, Cloneable {

	private String name;
	private int age;
	protected String species;
	protected String color;

	//Create dog
	public Dog(String name, int age, String species, String color) {
		
		this.name = name;
		this.age = age;
		this.species = species;
		this.color = color;
	}

	//=========================================================================================================

	//Show dog movement
	@Override
	public void move() {
		
		System.out.println(name + " runs.");
	}

	//=========================================================================================================

	//Show dog sound
	@Override
	public void makeSound() {
		
		System.out.println(name + " barks.");
	}

	//=========================================================================================================

	//Get dog name
	@Override
	public String getName() {
		
		return name;
	}

	//=========================================================================================================

	//Get dog age
	@Override
	public int getAge() {
		
		return age;
	}

	//=========================================================================================================

	//Copy dog
	@Override
	public Dog clone() {
		
		try {
			
			return (Dog) super.clone();
		} catch (CloneNotSupportedException error) {
			
			throw new AssertionError(error);
		}
	}

	//=========================================================================================================

	//Compare dogs
	@Override
	public boolean equals(Object object) {
		
		if (this == object) {
			
			return true;
		}

		if (object == null || getClass() != object.getClass()) {
			
			return false;
		}

		Dog otherDog = (Dog) object;

		return age == otherDog.age
				&& Objects.equals(name, otherDog.name)
				&& Objects.equals(species, otherDog.species)
				&& Objects.equals(color, otherDog.color);
	}

	//=========================================================================================================

	//Use same fields as equals
	@Override
	public int hashCode() {
		
		return Objects.hash(name, age, species, color);
	}

	//=========================================================================================================

	//Format dog info
	@Override
	public String toString() {
		
		return String.format("Dog\nName: %s\nAge: %d\nSpecies: %s\nColor: %s",
				name, age, species, color);
	}
}