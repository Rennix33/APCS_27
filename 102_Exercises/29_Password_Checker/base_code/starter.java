import java.util.*;
import java.io.*;

class starter {
    static boolean character(String p, String y){
            for(int j = 0; j < y.length(); j++){
                if(p.indexOf(y.substring(j, j+1)) != -1){
                    return true;
                }
            }
            return false;
        }
	public static void main(String args[]) throws Exception {
		//Creating File instance to reference text file in Java
        File text = new File("./passwords.txt");			// This file must be in the same folder as your java/class files.
     
        //Creating Scanner instance to read File in Java
        Scanner numLines = new Scanner(text);			// Scanner for counting number of lines
        Scanner sc = new Scanner(text);					// New Scanner for taking in the lines.
     
	 	// Count number of lines in text file.
		int count = 0; 
        while(numLines.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
			numLines.nextLine();
            count++;
        }  
		
		String [] passwords = new String[count];		// This is the array you will be using.

        //Reading each line of the file using Scanner class
		int i = 0;
        while(sc.hasNextLine()){		//Checks if there's a nextLine, breaks if none found.
            String line = sc.nextLine();
            passwords[i] = line;
			i++;
        }  

		/* ----------------------------------------------------------------------------------------- */
		String y = "!@#$%^&";
        
        
        
        int strength1 = 0;
        int strength2 = 0;
        int strength3 = 0;

        for(int z = 0; z < passwords.length; z++){
            if(passwords[z].length() > 7){
                strength1++;
            }
            else if(character(passwords[z], y)){
                strength2++;
            }
            else{
                strength3++;
            }
        }
        
        System.out.println("There are " + strength1 + " with strength level 1 with 8 or more characters");
        System.out.println("There are " + strength2 + " with strength level 2");
        System.out.print("There are " + strength3 + " with strength level 3");
		
	}
}
        