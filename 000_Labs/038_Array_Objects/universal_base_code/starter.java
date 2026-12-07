/*
 *	Author:  
 *  Date: 
*/


import pkg.*;
import java.util.*;

class starter {
    public static void main(String args[]) {

        Wizard[] x = new Wizard[100];
        Warrior[] y = new Warrior[100];

        for(int i = 0; i < 100; i++){
            x[i] = new Wizard();
            y[i] = new Warrior();
        }

        int w = 0;
        int z = 0;

        while(w < 100 && z < 100){

            x[w].attack(y[z]);

            if(y[z].isDead()){
                z++;
            }

            if(z < 100){
                y[z].attack(x[w]);

                if(x[w].isDead()){
                    w++;
                }
            }
        }

        if(w == 100){
            System.out.println("The Warriors won!");
            System.out.println("Warriors left: " + (100 - z));
            System.out.println("Wizards left: 0");
        }
        else{
            System.out.println("The Wizards won!");
            System.out.println("Wizards left: " + (100 - w));
            System.out.println("Warriors left: 0");
        }
    }
}

