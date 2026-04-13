package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class FullNameParser {


    static void main() {
        start();
    }

    public static void  start(){
        Scanner scanner = new Scanner(System.in);


        System.out.println("Please enter your name");
        String[] splitNames = scanner
                .nextLine()
                .strip()
                .split("\\s+");






        IO.println();
        IO.println("---------------- Your Name ---------------------");
        for (int i =0; i < splitNames.length; i++){

            String name = splitNames[i];

            if (splitNames.length == 3){

                switch (i){

                    case 0 -> IO.println("First Name: " + name);
                    case 1 -> IO.println("Middle Name: " + (name.equalsIgnoreCase("") ? "No Middle Name" : name));
                    case 2 -> IO.println("Last Name: " + name );

                }

            } else if (splitNames.length == 2) {
                switch (i){

                    case 0 -> IO.println("First Name: " + name);
                    case 1 -> IO.println("Last Name: " + name );

                }
            }


        }


    }


}
