/**
 *  Java program to use Calendar.
 */

package com.mycalendar;

import java.util.Calendar;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating Calendar instance.
        Calendar myCalendar = Calendar.getInstance();

        // Printing date and time now.
        System.out.println(myCalendar.getTime());

        // Printing calendar type.
        System.out.println(myCalendar.getCalendarType());

    }
}