/*
	Author:
	Date:
*/
import java.util.*;

class starter {
	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Type a sentence: ");
		String s = sc.nextLine();
		while(s.indexOf(" ") > -1){
			int n = s.indexOf(" ");
			s = s.substring(0, n);
			System.out.print(s.substring(0, 1).toLowerCase());
			
			
			
		}
		
		

	}
}
