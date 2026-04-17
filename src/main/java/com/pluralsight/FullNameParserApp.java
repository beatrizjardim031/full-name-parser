package com.pluralsight;

import java.util.Scanner;

public class FullNameParserApp {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("Please enter your full name: ");
        String fullName = input.nextLine();


        String[] parts = fullName.trim().split(" ");
        String firstName = "";
        String middleName = "";
        String lastName = "";

        if(parts.length == 2) {
            firstName = parts[0];
            lastName = parts[1];

        } if(parts.length == 3) {
            firstName = parts[0];
            middleName = parts[1];
            lastName = parts[2];

        }if((middleName.isEmpty())) {
            middleName = "(none)";
        }
        System.out.println("First name: " + firstName);
        System.out.println("Middle name: " + middleName);
        System.out.println("Last name: " + lastName);
    }



}
