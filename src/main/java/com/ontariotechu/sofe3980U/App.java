package com.ontariotechu.sofe3980U;

import org.joda.time.LocalTime;
import java.util.Scanner;

/**
 * Binary Calculator Application
 *
 */
public class App 
{
	/**
	* Main program:  Interactive binary calculator that performs various operations
	*
	* @param args: not used
	*/
    public static void main( String[] args )
    {
		LocalTime currentTime = new LocalTime();
		System.out.println("====================================");
		System.out.println("   Binary Calculator Application   ");
		System.out.println("====================================");
		System.out.println("Current local time: " + currentTime);
		System.out.println();
		
		Scanner scanner = new Scanner(System.in);
		
		// Get first binary number
		System.out.print("Enter the first binary number: ");
		String input1 = scanner.nextLine();
		Binary binary1 = new Binary(input1);
        System.out.println("First binary number: " + binary1.getValue());
		
		// Get second binary number
		System.out.print("Enter the second binary number: ");
		String input2 = scanner.nextLine();
		Binary binary2 = new Binary(input2);
        System.out.println("Second binary number: " + binary2.getValue());
		
		System.out.println();
		System.out.println("====================================");
		System.out.println("           Operations               ");
		System.out.println("====================================");
		
		// Perform Addition
		Binary sum = Binary.add(binary1, binary2);
		System.out.println("Addition:       " + binary1.getValue() + " + " + binary2.getValue() + " = " + sum.getValue());
		
		// Perform OR
		Binary orResult = Binary.or(binary1, binary2);
		System.out.println("Bitwise OR:     " + binary1.getValue() + " | " + binary2.getValue() + " = " + orResult.getValue());
		
		// Perform AND
		Binary andResult = Binary.and(binary1, binary2);
		System.out.println("Bitwise AND:    " + binary1.getValue() + " & " + binary2.getValue() + " = " + andResult.getValue());
		
		// Perform Multiplication
		Binary product = Binary.multiply(binary1, binary2);
		System.out.println("Multiplication: " + binary1.getValue() + " * " + binary2.getValue() + " = " + product.getValue());
		
		System.out.println("====================================");
		
		scanner.close();
    }
}