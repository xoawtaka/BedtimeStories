package com.pluralsight;

import java.util.Arrays;
import java.util.Scanner;

public class BedtimeStoriesApp {
    public static void main(String[] args) {

        String[] bedtimeStories = new String[]{
                Arrays.toString(bedtimeStories = new String[]{"goldilocks.txt"}),
                "hansel_and_gretel.txt",
                "mary_had_a_little_lamb.txt"
        };
        System.out.println(bedtimeStories[0]);

        Scanner sc = new Scanner(System.in);
        String choice = sc.nextLine();

        while (!choice.equalsIgnoreCase("exit")) {
            switch (choice) {
                case "1":
            }
        }

        System.out.println("Enter the name of a story: ");
    }
}
