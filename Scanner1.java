package Lessons.ScannerClass;

import java.util.*;

public class Scanner1 {
    public static void main(String[]args){

        Scanner keysIn=new Scanner(System.in);                  //in is an object in the System class
        System.out.println("please enter two integer numbers");
        int i1=keysIn.nextInt();                                //keysin is and object of Scanner class. you can change it for anything you want
        int i2=keysIn.nextInt();                                //scanner object will understand numbers if the are separated by white space , tab , or enter
        System.out.println("i1= "+i1);
        System.out.println("i2= "+i2);
        System.out.println("i1 + i2= "+(i1+i2));


    }

}