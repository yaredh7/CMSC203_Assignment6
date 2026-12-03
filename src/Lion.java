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

public class Lion implements Animal {

	private String name;
	private int age;
	private String species;
	private String color;

	//Create lion
	public Lion(String name, int age, String species, String color) {

		this.name = name;
		this.age = age;
		this.species = species;
		this.color = color;
	}

	//=========================================================================================================

	//Show lion movement
	@Override
	public void move() {

		System.out.println(name + " walks.");
	}

	//=========================================================================================================

	//Show lion sound
	@Override
	public void makeSound() {

		System.out.println(name + " roars.");
	}

	//=========================================================================================================

	//Get lion name
	@Override
	public String getName() {

		return name;
	}

	//=========================================================================================================

	//Get lion age
	@Override
	public int getAge() {

		return age;
	}

	//=========================================================================================================

	//Compare lions
	@Override
	public boolean equals(Object object) {

		if (this == object) {

			return true;
		}

		if (object == null || getClass() != object.getClass()) {

			return false;
		}

		Lion otherLion = (Lion) object;

		return age == otherLion.age
				&& Objects.equals(name, otherLion.name)
				&& Objects.equals(species, otherLion.species)
				&& Objects.equals(color, otherLion.color);
	}

	//=========================================================================================================

	//Use same fields as equals
	@Override
	public int hashCode() {

		return Objects.hash(name, age, species, color);
	}

	//=========================================================================================================

	//Format lion info
	@Override
	public String toString() {

		return String.format("Lion\nName: %s\nAge: %d\nSpecies: %s\nColor: %s",
				name, age, species, color);
	}
}