/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static void main(String args[]) {
		int size = (int) (Math.random() * 150) + 51;
		int [] arr = new int[size];

		for(int i = 0; i < arr.length; i++){
			int x = (int)((Math.random()) * 100) + 1;
			arr[i] = x;
		}
		int min = arr[0], max = arr[0], sum = 0;
        for (int i = 0; i < size; i++) {
            min = Math.min(min, arr[i]);
            max = Math.max(max, arr[i]);
            sum += arr[i];
        }
		System.out.println("Elements: " + size);
        System.out.println("Min: " + min);
        System.out.println("Max: " + max);
        System.out.println("Avg: " + (double) sum / size);




		
	}
}
