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

public class TicketingOfficeTestStudent {

	//Check starting office values
	@Test
	void testConstructor() {

		TicketingOffice office = new TicketingOffice("Blue", 30.0, 20.0);

		assertEquals("Blue", office.getColor());
		assertEquals(30.0, office.getLength(), 0.001);
		assertEquals(20.0, office.getWidth(), 0.001);
		assertEquals("Ticketing Office", office.getBuildingType());
	}

	//=========================================================================================================

	//Check updated office values
	@Test
	void testSetters() {

		TicketingOffice office = new TicketingOffice("Blue", 30.0, 20.0);

		office.setSize(40.5, 15.0);
		office.setColor("Red");
		office.setBuildingType("Main Ticket Booth");

		assertEquals(40.5, office.getLength(), 0.001);
		assertEquals(15.0, office.getWidth(), 0.001);
		assertEquals("Red", office.getColor());
		assertEquals("Main Ticket Booth", office.getBuildingType());
	}

	//=========================================================================================================

	//Check formatted office info
	@Test
	void testToString() {

		TicketingOffice office = new TicketingOffice("Blue", 30.0, 20.0);
		String expectedInfo = "Building Type: Ticketing Office\nColor: Blue\nLength: 30.00\nWidth: 20.00";

		assertEquals(expectedInfo, office.toString());
	}
}