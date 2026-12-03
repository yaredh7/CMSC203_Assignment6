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

import java.util.NoSuchElementException;
import java.util.Scanner;

public class CircusDriverApp {

	//Run circus menu
	public static void main(String[] args) {

		Circus circus = new Circus();

		try (Scanner scanner = new Scanner(System.in)) {

			System.out.println("Welcome to Bob's Circus Management System!");

			int choice;

			do {

				showMenu();
				choice = readChoice(scanner, "Choose an option: ", 1, 11);

				switch (choice) {

					case 1:
						handleAddAnimal(circus, scanner);
						break;
					case 2:
						handleAddPerson(circus, scanner);
						break;
					case 3:
						handleAddBuilding(circus, scanner);
						break;
					case 4:
						handleGenerateTicket(scanner);
						break;
					case 5:
						System.out.println("Displaying all animals:");
						circus.displayAllAnimals();
						break;
					case 6:
						System.out.println("Displaying all persons:");
						circus.displayAllPersons();
						break;
					case 7:
						System.out.println("Displaying all buildings:");
						circus.displayAllBuildings();
						break;
					case 8:
						circus.sortAnimalsByAge();
						System.out.println("Animals sorted by age.");
						break;
					case 9:
						circus.sortAnimalsByName();
						System.out.println("Animals sorted by name.");
						break;
					case 10:
						String searchName = readText(scanner, "Enter animal name to search: ");
						circus.searchAnimalByName(searchName);
						break;
					case 11:
						break;
				}
			} while (choice != 11);

		} catch (NoSuchElementException error) {

			System.out.println("Input ended.");
		}

		System.out.println("Exiting Bob's Circus Management System. Goodbye!");
		System.out.println("Programmer: Yared Hailegebriel");
	}

	//=========================================================================================================

	//Show menu options
	private static void showMenu() {

		System.out.println("\nMenu:");
		System.out.println("1. Add Animal");
		System.out.println("2. Add Person");
		System.out.println("3. Add Building");
		System.out.println("4. Generate Ticket");
		System.out.println("5. Display All Animals");
		System.out.println("6. Display All Persons");
		System.out.println("7. Display All Buildings");
		System.out.println("8. Sort Animals by Age");
		System.out.println("9. Sort Animals by Name");
		System.out.println("10. Search Animal by Name");
		System.out.println("11. Exit");
	}

	//=========================================================================================================

	//Read text input
	private static String readText(Scanner scanner, String prompt) {

		System.out.print(prompt);
		return scanner.nextLine().trim();
	}

	//=========================================================================================================

	//Check for whole number
	private static int validateInput(Scanner scanner) throws CustomInputMismatchException {

		String input = scanner.nextLine().trim();

		try {

			return Integer.parseInt(input);
		} catch (NumberFormatException error) {

			throw new CustomInputMismatchException("Invalid input. Enter a whole number.");
		}
	}

	//=========================================================================================================

	//Read whole number in range
	private static int readChoice(Scanner scanner, String prompt, int minimum, int maximum) {

		while (true) {

			System.out.print(prompt);

			try {

				int choice = validateInput(scanner);

				if (choice >= minimum && choice <= maximum) {

					return choice;
				}

				System.out.printf("Enter a number from %d to %d.%n", minimum, maximum);
			} catch (CustomInputMismatchException error) {

				System.out.println(error.getMessage());
			}
		}
	}

	//=========================================================================================================

	//Read nonnegative number
	private static double readNumber(Scanner scanner, String prompt) {

		while (true) {

			String input = readText(scanner, prompt);

			try {

				double number = Double.parseDouble(input);

				if (Double.isFinite(number) && number >= 0.0) {

					return number;
				}
			} catch (NumberFormatException error) {

				//Show same message for invalid text
			}

			System.out.println("Enter a number of 0 or more.");
		}
	}

	//=========================================================================================================

	//Add animal
	private static void handleAddAnimal(Circus circus, Scanner scanner) {

		System.out.println("1. Dog\n2. Bird\n3. Horse\n4. Lion");
		int animalType = readChoice(scanner, "Choose an animal type: ", 1, 4);

		String name = readText(scanner, "Enter animal name: ");
		int age = readChoice(scanner, "Enter age: ", 0, Integer.MAX_VALUE);
		String species = readText(scanner, "Enter species: ");
		String color = readText(scanner, "Enter color: ");

		Animal animal;

		switch (animalType) {

			case 1:
				animal = new Dog(name, age, species, color);
				break;
			case 2:
				animal = new Bird(name, age, species, color);
				break;
			case 3:
				animal = new Horse(name, age, species, color);
				break;
			default:
				animal = new Lion(name, age, species, color);
				break;
		}

		circus.addAnimal(animal);
		System.out.println("Animal added.");
		animal.move();
		animal.makeSound();
	}

	//=========================================================================================================

	//Add person
	private static void handleAddPerson(Circus circus, Scanner scanner) {

		System.out.println("1. Clerk\n2. Acrobatic");
		int personType = readChoice(scanner, "Choose a person type: ", 1, 2);

		String name = readText(scanner, "Enter name: ");
		int age = readChoice(scanner, "Enter age: ", 0, Integer.MAX_VALUE);
		int yearsWorked = readChoice(scanner, "Enter years worked: ", 0, age);
		String job = readText(scanner, "Enter job: ");

		if (personType == 1) {

			circus.addPerson(new Clerk(name, age, yearsWorked, job));
		} else {

			circus.addPerson(new Acrobatic(name, age, yearsWorked, job));
		}

		System.out.println("Person added.");
	}

	//=========================================================================================================

	//Add building
	private static void handleAddBuilding(Circus circus, Scanner scanner) {

		System.out.println("1. Arena\n2. Ticketing Office");
		int buildingType = readChoice(scanner, "Choose a building type: ", 1, 2);

		String color = readText(scanner, "Enter color: ");
		double length = readNumber(scanner, "Enter length: ");
		double width = readNumber(scanner, "Enter width: ");

		if (buildingType == 1) {

			circus.addBuilding(new Arena(color, length, width));
		} else {

			circus.addBuilding(new TicketingOffice(color, length, width));
		}

		System.out.println("Building added.");
	}

	//=========================================================================================================

	//Generate ticket receipt
	private static void handleGenerateTicket(Scanner scanner) {

		double basePrice = readNumber(scanner, "\nEnter ticket base price: ");
		double totalAmount = 0.0;
		StringBuilder ticketInfo = new StringBuilder();
		ticketInfo.append(String.format("Regular ticket price: $%.2f%n%n", basePrice));

		DayOfWeek[] days = DayOfWeek.values();
		String[] customerNames = {"child", "student", "adult", "senior"};
		double[] customerDiscounts = {0.10, 0.10, 0.0, 0.05};
		String[] seatNames = {"Lower level", "T-level", "Upper level"};
		String response;

		do {

			//Choose day
			System.out.println("\nSelect day of the week:");

			for (int index = 0; index < days.length; index++) {

				DayOfWeek day = days[index];
				System.out.printf("%d. %s (%.0f%% discount)%n",
						index + 1, day, day.getDiscount() * 100);
			}

			int dayChoice = readChoice(scanner, "Enter your choice: ", 1, days.length);
			DayOfWeek selectedDay = days[dayChoice - 1];

			//Choose customer type
			System.out.println("\n1. Child (10% discount)");
			System.out.println("2. Student (10% discount)");
			System.out.println("3. Adult");
			System.out.println("4. Senior (5% discount)");
			int customerChoice = readChoice(scanner, "Choose customer type: ", 1, 4);

			//Choose seat location
			System.out.println("\n1. Lower level");
			System.out.println("2. T-level (double ticket price)");
			System.out.println("3. Upper level (5% discount)");
			int seatChoice = readChoice(scanner, "Choose seat location: ", 1, 3);
			int numberOfTickets = readChoice(scanner, "Enter number of tickets: ", 1, Integer.MAX_VALUE);

			//Apply discounts
			double dayDiscount = selectedDay.getDiscount();
			double customerDiscount = customerDiscounts[customerChoice - 1];
			double seatMultiplier = seatChoice == 2 ? 2.0 : 1.0;
			double seatDiscount = seatChoice == 3 ? 0.05 : 0.0;
			double ticketPrice = basePrice * seatMultiplier * (1 - dayDiscount)
					* (1 - customerDiscount) * (1 - seatDiscount);

			//Add group amount
			double groupAmount = Math.round(ticketPrice * numberOfTickets * 100) / 100.0;
			totalAmount += groupAmount;

			ticketInfo.append(String.format(
					"%d %s ticket(s): $%.2f | %s | %s | Day %.0f%%, customer %.0f%%, seat %.0f%%%s%n",
					numberOfTickets, customerNames[customerChoice - 1], groupAmount,
					selectedDay, seatNames[seatChoice - 1], dayDiscount * 100,
					customerDiscount * 100, seatDiscount * 100,
					seatChoice == 2 ? " (double price)" : ""));

			//Ask for another group
			do {

				response = readText(scanner, "\nDo you want to add more tickets? (y/n): ");

				if (!response.equalsIgnoreCase("y") && !response.equalsIgnoreCase("n")) {

					System.out.println("Enter y or n.");
				}
			} while (!response.equalsIgnoreCase("y") && !response.equalsIgnoreCase("n"));

		} while (response.equalsIgnoreCase("y"));

		System.out.println("\nTicket Calculation Details:");
		System.out.println("---------------------------");
		System.out.print(ticketInfo);
		System.out.printf("Final Total Amount: $%.2f%n", totalAmount);
		System.out.println("Enjoy the show!");
	}
}