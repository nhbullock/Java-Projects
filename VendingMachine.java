// Nate Bullock
// Programming Practice Assignment 1
// CIS 611
// Vending Machine Program


package Assignments;

import javax.swing.*;

public class VendingMachine {

	public static void main(String[] args) {
		// Declare Variables
		String itemName = "";
		double itemPrice = 0;
		String menu;
		String billAmt;
		String balMessage = "";
		String summary;
		int choice;
		int bill;
		double balancePrice = 0;
		
		// Display Menu
		menu = "1. Trail Mix \t\t\t $1.25" + "\n2. Snickers \t\t\t $2.00" + "\n3. Chewing gum \t\t $0.50" + "\n4. Cheetos \t\t\t $5.75";
		
		// Get input from user
		while(true) {
			try {
				choice = Integer.parseInt(JOptionPane.showInputDialog(null, new JTextArea(menu)));
				if (choice > 4 || choice < 0)
					throw new Exception();
				else
					break;
			 }// end try
			catch (Exception ex) {
				JOptionPane.showMessageDialog(null, "Invalid entry. Choose menu item 1-4.");
			}
		}//end while
		
		// Assign names and prices
		switch (choice) {
			case 1:
				itemName = "Trail Mix";
				itemPrice = 1.25;
				break;
			case 2:
				itemName = "Snickers";
				itemPrice = 2.00;
				break;
			case 3:
				itemName = "Chewing gum";
				itemPrice = 0.50;
				break;
			case 4:
				itemName = "Cheetos";
				itemPrice = 5.75;
		}//end switch
		
		billAmt = "Please insert money for " + itemName + "\n" +
				  "Expected money is $" + itemPrice + "\n" +
				  "You may insert only $1, $5, and $10 bills \n" +
				  "We accept only one of these 3 bills \n" + "Cards and changes are not accepted";
				  
		while(true) {
			try {
				bill = Integer.parseInt(JOptionPane.showInputDialog(null, new JTextArea(billAmt)));
				if (bill!=1 && bill!=5 && bill!=10)
					throw new Exception();
				else if (bill < itemPrice)
					JOptionPane.showMessageDialog(null, "Insufficient funds. Please insert a bill to cover $"+itemPrice);
				else
					break;
				}//end try
			catch (Exception ex) {
				JOptionPane.showMessageDialog(null, "We only accept $1, $5, and $10 bills.");
			}
		}//end while
		
		balancePrice = bill - itemPrice;
		if (balancePrice > 5)
			balMessage = "\t" + "1 * $5 \n" + (int)(balancePrice - 5) + " * $1 \n";
		else if (balancePrice > 1)
			balMessage = "\t" + (int)(balancePrice) + " * $1 \n";
		if ((balancePrice - (int)balancePrice)/0.25==3)
			balMessage += "\t" + "2 * $0.50" + "\n\t" + "1 * $0.25";
		else if ((balancePrice - (int)balancePrice)/0.25==2)
			balMessage += "\t" + "2 * $0.50";
		else if ((balancePrice - (int)balancePrice)/0.25==1)
			balMessage += "\t" + "1 * $0.25";
		
		summary = "Your selected item number " + choice + " which is " + itemName + "\n\n" +
				  "Cost of " + itemName + " is \t$" + itemPrice + "\n" +
				  "You inserted \t\t$" + bill + "\n" + 
				  "Your balance is \t$" + balancePrice +
				  "\n\nThe change you get is:\n"; 
				  
		
		JOptionPane.showMessageDialog(null, new JTextArea(summary + balMessage));
		
		
	}//end main

}//end class
