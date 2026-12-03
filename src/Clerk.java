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

public class Clerk extends Person {

	private String job;

	//Create clerk
	public Clerk(String name, int age, int yearsWorked, String job) {
		
		super(name, age, yearsWorked);
		this.job = job;
	}

	//=========================================================================================================

	//Get job
	public String getJob() {
		
		return job;
	}

	//=========================================================================================================

	//Format clerk details
	@Override
	public String toString() {
		
		return String.format("Name: %s\nAge: %d\nYears Worked: %d\nJob: %s",
				getName(), getAge(), getYearsWorked(), job);
	}
}