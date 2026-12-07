/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your full name: ");
		String name = sc.nextLine();
		System.out.print("Hello Mr. "+ name.substring(name.indexOf(" ") + 1));
		


		
	}
}
