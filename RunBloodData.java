
package com.mycompany.runblooddata;

import java.util.*;
public class RunBloodData {

    public static void main(String[] args) {
        Scanner Bloody = new Scanner(System.in);

     System.out.print("ENTER YOUR BLOOD TYPE: ");
        String bbt = Bloody.nextLine();
        System.out.print("ENTER YOUR RHESUS FACTOR: ");
        String rrf = Bloody.nextLine();

        BloodData bd = new BloodData();
        bd.setBloodType(bbt.isEmpty() ? "O" : bbt);
        bd.setRhFactor(rrf.isEmpty() ? "+" : rrf);
        bd.display();

    
        System.out.print("ENTER YOUR BLOOD TYPE: ");
        String bbt1 = Bloody.nextLine();
        System.out.print("ENTER YOUR RHESUS FACTOR: ");
        String rrf1 = Bloody.nextLine();

        BloodData bd2 = new BloodData();
        bd2.setBloodType(bbt1.isEmpty() ? "O" : bbt1);
        bd2.setRhFactor(rrf1.isEmpty() ? "+" : rrf1);
        bd2.display();
    }
}





