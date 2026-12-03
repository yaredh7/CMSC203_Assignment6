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

public class TicketingOffice implements Building {

	private String color;
	private double length;
	private double width;
	private String buildingType;

	//Create ticketing office
	public TicketingOffice(String color, double length, double width) {

		this.color = color;
		this.length = length;
		this.width = width;
		this.buildingType = "Ticketing Office";
	}

	//=========================================================================================================

	//Set office size
	@Override
	public void setSize(double length, double width) {

		this.length = length;
		this.width = width;
	}

	//=========================================================================================================

	//Get length
	@Override
	public double getLength() {

		return length;
	}

	//=========================================================================================================

	//Get width
	@Override
	public double getWidth() {

		return width;
	}

	//=========================================================================================================

	//Set color
	@Override
	public void setColor(String color) {

		this.color = color;
	}

	//=========================================================================================================

	//Get color
	@Override
	public String getColor() {

		return color;
	}

	//=========================================================================================================

	//Set building type
	@Override
	public void setBuildingType(String type) {

		this.buildingType = type;
	}

	//=========================================================================================================

	//Get building type
	@Override
	public String getBuildingType() {

		return buildingType;
	}

	//=========================================================================================================

	//Format office info
	@Override
	public String toString() {

		return String.format("Building Type: %s\nColor: %s\nLength: %.2f\nWidth: %.2f",
				buildingType, color, length, width);
	}
}