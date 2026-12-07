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
		System.out.print("Enter a word: ");
		String word = sc.nextLine(); 
		String x = new String(word);
		for(int i = 0; i < x.length(); i++){
			System.out.println(x.substring(i, i + 1));
		}
		//System.out.print(word.substring(0));
       
	   
	    }


		
	}

