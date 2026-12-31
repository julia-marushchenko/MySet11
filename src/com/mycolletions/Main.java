/**
 *  Java program to store numbers.
 */

package com.mycolletions;

import java.util.HashSet;
import java.util.Set;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Create.
        Set<Double> mySet = new HashSet<>();

        // Add.
        mySet.add(6.7);
        mySet.add(7.1);
        mySet.add(5.1);
        mySet.add(4.6);
        mySet.add(3.1);

        // Display.
        System.out.println("Set: " + mySet); // Output: Set: [5.1, 4.6, 3.1, 6.7, 7.1]

        // Update.
        mySet.add(4.1);
        mySet.add(5.2);

        // Display.
        System.out.println("Set: " + mySet); // Output: Set: [5.1, 4.6, 3.1, 4.1, 6.7, 5.2, 7.1]

        // Delete.
        mySet.remove(6.7);

        // Display.
        System.out.println("Set: " + mySet); // Output: Set: [5.1, 4.6, 3.1, 4.1, 5.2, 7.1]

        // Clear.
        mySet.clear();

    }
}