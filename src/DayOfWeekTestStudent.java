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

public class DayOfWeekTestStudent {

	//Check weekday discounts
	@Test
	void testWeekdayDiscounts() {

		assertEquals(0.10, DayOfWeek.MONDAY.getDiscount(), 0.001);
		assertEquals(0.10, DayOfWeek.TUESDAY.getDiscount(), 0.001);
		assertEquals(0.10, DayOfWeek.WEDNESDAY.getDiscount(), 0.001);
		assertEquals(0.10, DayOfWeek.THURSDAY.getDiscount(), 0.001);
		assertEquals(0.10, DayOfWeek.FRIDAY.getDiscount(), 0.001);
	}

	//=========================================================================================================

	//Check weekend discounts
	@Test
	void testWeekendDiscounts() {

		assertEquals(0.0, DayOfWeek.SATURDAY.getDiscount(), 0.001);
		assertEquals(0.0, DayOfWeek.SUNDAY.getDiscount(), 0.001);
	}
}