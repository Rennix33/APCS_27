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

        System.out.println("What is your biggest pet peeve?");
        String peeve = sc.nextLine();

        System.out.println("\nOh, REALLY?");
        System.out.println("You said: \"" + peeve + "\"");
        System.out.println("\nWow. That must be \tSO annoying.");
        System.out.println("I can't believe people actually do that!");
        System.out.println("\nAnyway...");
        System.out.println("\"Thanks for sharing!\" \\\\ Have a great day!");

    }
}