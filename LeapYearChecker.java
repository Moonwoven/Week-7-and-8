package org.example.Level2;

import java.util.Scanner;

public class LeapYearChecker {

    // Method to check leap year
    public boolean isLeapYear(int year) {
        if (year < 1582) {
            return false;
        }

        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            return true;
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a year: ");
        int year = input.nextInt();

        LeapYearChecker obj = new LeapYearChecker();

        if (obj.isLeapYear(year)) {
            System.out.println("Leap Year");
        } else {
            System.out.println("Not a Leap Year");
        }
    }
}