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

import java.util.ArrayList;
import java.util.List;

public class Circus {

	private List<Animal> animals;
	private List<Person> persons;
	private List<Building> buildings;

	//Create empty lists
	public Circus() {
		
		animals = new ArrayList<>();
		persons = new ArrayList<>();
		buildings = new ArrayList<>();
	}

	//=========================================================================================================

	//Add building
	public void addBuilding(Building building) {
		
		buildings.add(building);
	}

	//=========================================================================================================

	//Show all buildings
	public void displayAllBuildings() {
		
		for (Building building : buildings) {
			System.out.println(building);
			System.out.println();
		}
	}

	//=========================================================================================================

	//Add person
	public void addPerson(Person person) {
		
		persons.add(person);
	}

	//=========================================================================================================

	//Show all persons
	public void displayAllPersons() {
		
		for (Person person : persons) {
			
			System.out.println(person);
			System.out.println();
		}
	}

	//=========================================================================================================

	//Add animal
	public void addAnimal(Animal animal) {
		
		animals.add(animal);
	}

	//=========================================================================================================

	//Get animal list
	public List<Animal> getAnimals() {
		
		return animals;
	}

	//=========================================================================================================

	//Show all animals
	public void displayAllAnimals() {
		
		for (Animal animal : animals) {
			
			System.out.println(animal);
			System.out.println();
		}
	}

	//=========================================================================================================

	//Sort animals by age
	public void sortAnimalsByAge() {
		
		for (int index = 0; index < animals.size() - 1; index++) {
			
			int youngestIndex = index;

			//Find youngest remaining animal
			for (int nextIndex = index + 1; nextIndex < animals.size(); nextIndex++) {
				if (animals.get(nextIndex).getAge() < animals.get(youngestIndex).getAge()) {
					youngestIndex = nextIndex;
				}
			}

			//Swap animals
			Animal currentAnimal = animals.get(index);
			animals.set(index, animals.get(youngestIndex));
			animals.set(youngestIndex, currentAnimal);
		}
	}

	//=========================================================================================================

	//Sort animals by name
	public void sortAnimalsByName() {
		
		for (int index = 0; index < animals.size() - 1; index++) {
			
			int firstNameIndex = index;

			//Find first remaining name
			for (int nextIndex = index + 1; nextIndex < animals.size(); nextIndex++) {
				
				String nextName = animals.get(nextIndex).getName();
				String firstName = animals.get(firstNameIndex).getName();

				if (nextName.compareToIgnoreCase(firstName) < 0) {
					
					firstNameIndex = nextIndex;
				}
			}

			//Swap animals
			Animal currentAnimal = animals.get(index);
			animals.set(index, animals.get(firstNameIndex));
			animals.set(firstNameIndex, currentAnimal);
		}
	}

	//=========================================================================================================

	//Find animal by name
	public Animal searchAnimalByName(String searchName) {
		
		for (Animal animal : animals) {
			if (animal.getName().equalsIgnoreCase(searchName)) {
				
				System.out.println("Animal found:");
				System.out.println(animal);
				return animal;
			}
		}

		System.out.println("Animal not found: " + searchName);
		return null;
	}
}