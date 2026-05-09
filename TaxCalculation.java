// Nate Bullock
// Programming Practice Assignment 1
// CIS 611
// Tax Calculation Program

package Assignments;

import javax.swing.JOptionPane;

public class TaxCalculation {

	public static void main(String[] args) throws Exception {
		// declare variables
		int income;
		String maritalStatus;
		double tax = 0;

		//Get Inputs from User
		
		//Get Income
		while(true) {
		try { 
		income = Integer.parseInt(JOptionPane.showInputDialog("Enter your income:"));
		if (income < 0) 
			throw new Exception();
		break;
		}
		catch (Exception ex) {
			JOptionPane.showMessageDialog(null, "Invalid income. Must be whole number greater than zero.");
		}
		}// end while
		
		//Get Marital Status
		while(true) {
			maritalStatus = JOptionPane.showInputDialog("Enter your marital status (Single or Married):");
			if (!maritalStatus.matches("Single")&&!maritalStatus.matches("Married"))
				JOptionPane.showMessageDialog(null, "Invalid Marital Status, must be Single or Married.");
			else
				break;
		} // end while
		//Calculate Tax
		switch(maritalStatus) {
			case "Single":
				if (income <= 8350) 
					tax = income * 0.10;
				else if (income <= 33950)
					tax =  8350 * 0.10 + (income - 8350) * 0.15;
				else if (income <= 82250)
					tax =  8350 * 0.10 + (33950 - 8350) * 0.15 + (income - 33950) * 0.25;
				else if (income <= 171550)
					tax =  8350 * 0.10 + (33950 - 8350) * 0.15 + (82250 - 33950) * 0.25 + (income - 82250) * 0.28;
				else if (income <= 372950)
					tax =  8350 * 0.10 + (33950 - 8350) * 0.15 + (82250 - 33950) * 0.25 + (171550 - 82250) * 0.28 + (income - 171550) * 0.33;
				else tax =  8350 * 0.10 + (33950 - 8350) * 0.15 + (82250 - 33950) * 0.25 
							+ (171550 - 82250) * 0.28 + (372950 - 171550) * 0.33 + (income - 372950) * 0.35;
				
				break;
			case "Married":
				if (income <= 16700) 
					tax = income * 0.10;
				else if (income <= 67900)
					tax =  16700 * 0.10 + (income - 16700) * 0.15;
				else if (income <= 137050)
					tax =  16700 * 0.10 + (67900 - 16700) * 0.15 + (income - 67900) * 0.25;
				else if (income <= 208850)
					tax =  16700 * 0.10 + (67900 - 16700) * 0.15 + (137050 - 67900) * 0.25 + (income - 137050) * 0.28;
				else if (income <= 372950)
					tax =  16700 * 0.10 + (67900 - 16700) * 0.15 + (137050 - 67900) * 0.25 + (208850 - 137050) * 0.28 + (income - 208850) * 0.33;
				else tax =  16700 * 0.10 + (67900 - 16700) * 0.15 + (137050 - 67900) * 0.25 
							+ (208850 - 137050) * 0.28 + (372950 - 208850) * 0.33 + (income - 372950) * 0.35;
		} // end switch
		
		//Create output
		String message;
		message = "Income: $" + income + "\n" + "Marital Status: " + maritalStatus + "\n" + "Tax: $" + tax;
		JOptionPane.showMessageDialog(null, message);
		
		
	} // end main

} // end class
