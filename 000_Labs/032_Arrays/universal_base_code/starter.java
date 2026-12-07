/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		int[] arr = new int[10];
		int y = 9;
		for(int i = 0; i < arr.length; i++){
			arr[i] = y;
			y--;
		}
		for(int i = 0; i < arr.length; i++){
		System.out.print(arr[i] + " ");
		}


		
	}
}
