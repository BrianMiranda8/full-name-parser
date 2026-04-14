package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class FullNameParser {


    static void main() {
        start();
    }

    public static void start() {

        Scanner scanner = new Scanner(System.in);

        ArrayList<String> standardizedNameList = new ArrayList<>();

        System.out.print("Please enter your name: ");
        // Get user input strip trailing and ending whitespaces and split on  whitespace characters between words
        String[] splitNames = scanner
                .nextLine()
                .strip()
                .split("\\s+");


        // create an array with three 3 elements if the user only inputs 2 names
        for (int i = 0; i < splitNames.length; i++) {

            String name = splitNames[i];

            if(splitNames.length == 2 && i == 1){
                standardizedNameList.add("");
            }

            standardizedNameList.add(name);
        }

        IO.println();
        IO.println("---------------- Your Name ---------------------");

        for (int i = 0; i < standardizedNameList.size(); i++) {

            String name = standardizedNameList.get(i);

                switch (i) {
                    case 0 -> IO.println("First Name: " + name);
                    case 1 -> IO.println("Middle Name: " + (name.equalsIgnoreCase("") ? "No Middle Name" : name));
                    case 2 -> IO.println("Last Name: " + name);

                }

        }


    }


}
