/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	public static String toStringArray(int[] arr) {

    String result = "";

    for(int i = 0; i < arr.length; i++){
        result += arr[i] + " ";
    }

    return result;
}

	public static double getArrayAverage(int[] arr) {
    int sum = 0;

    for(int i = 0; i < arr.length; i++) {
        sum += arr[i];
    }

    return (double)sum / arr.length;
}


	public static int getArrayMax(int[] arr) {
    int max = arr[0];

    for(int i = 0; i < arr.length; i++) {
        if(arr[i] > max) {
            max = arr[i];
        }
    }

    return max;
}

	public static int getArrayMin(int[] arr) {
    int min = arr[0];

    for(int i = 0; i < arr.length; i++) {
        if(arr[i] < min) {
            min = arr[i];
        }
    }

    return min;
}

	public static void main(String[] args) {
    int[] nums = new int[100];

    for (int i = 0; i < nums.length; i++) {
        nums[i] = (int)(Math.random() * 100) + 1;
    }

    System.out.println(toStringArray(nums));
    System.out.println("Average: " + getArrayAverage(nums));
    System.out.println("Maximum: " + getArrayMax(nums));
    System.out.println("Minimum: " + getArrayMin(nums));
	}	
}