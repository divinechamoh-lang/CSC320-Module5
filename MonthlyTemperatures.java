/**
 * Program:     MonthlyTemperatures.java
 * Description: Stores 12 months and their average temperatures in two parallel
 *              arrays. Prompts the user to enter a month name or "year".
 *              - Month name: displays that month's average temperature.
 *              - "year"    : displays all 12 months, the yearly average,
 *                            and the highest and lowest monthly averages.
 *              Input is case-insensitive. Invalid input re-prompts the user.
 *
 * Author:  Divine Chamoh
 * 
 */

import java.util.Scanner;

public class MonthlyTemperatures {

    public static void main(String[] args) {

        // ── Parallel arrays: months and their average temperatures (°F) ───────
        String[] months = {
            "January", "February", "March",     "April",
            "May",     "June",     "July",       "August",
            "September","October", "November",   "December"
        };

        double[] avgTemps = {
            32.5,  36.2,  46.8,  57.3,
            67.4,  76.9,  83.1,  81.4,
            72.6,  60.1,  47.5,  35.8
        };

        // ── Scanner and control variables ──────────────────────────────────────
        Scanner inputScanner = new Scanner(System.in);
        boolean keepRunning  = true;   // loop-control flag prevents endless loop

        // ── Program banner ─────────────────────────────────────────────────────
        System.out.println("============================================");
        System.out.println("      Monthly Temperature Lookup System     ");
        System.out.println("============================================");
        System.out.println("Enter a month name, \"year\", or \"quit\" to exit.");
        System.out.println("--------------------------------------------\n");

        // ── Main interaction loop ──────────────────────────────────────────────
        // keepRunning flag guarantees the loop eventually terminates (no endless loop).
        while (keepRunning) {

            System.out.print("Enter month or \"year\": ");
            String userInput = inputScanner.nextLine().trim();

            // ── Decision: check for quit first ─────────────────────────────────
            if (userInput.equalsIgnoreCase("quit")) {
                keepRunning = false;
                System.out.println("\nGoodbye!");

            // ── Decision: full-year report ──────────────────────────────────────
            } else if (userInput.equalsIgnoreCase("year")) {
                printYearReport(months, avgTemps);

            // ── Decision: single-month lookup ──────────────────────────────────
            } else {
                boolean found = false;

                // For-loop searches parallel arrays for a matching month name
                for (int i = 0; i < months.length; i++) {
                    if (months[i].equalsIgnoreCase(userInput)) {
                        System.out.printf("%n  %-12s:  %.1f F%n%n",
                                          months[i], avgTemps[i]);
                        found = true;
                        break;   // stop searching once found
                    }
                }

                if (!found) {
                    System.out.println(
                        "  [!] \"" + userInput + "\" not recognized. "
                        + "Please enter a valid month name, \"year\", or \"quit\".\n");
                }
            }
        } // end while

        inputScanner.close();
    } // end main

    // ── Helper method: yearly report ──────────────────────────────────────────
    /**
     * Iterates over both parallel arrays to print each month's temperature,
     * then calculates and displays the yearly average, highest, and lowest.
     *
     * @param months    array of month name strings
     * @param avgTemps  array of average temperatures matching months[]
     */
    private static void printYearReport(String[] months, double[] avgTemps) {

        double totalSum  = 0.0;
        double highTemp  = Double.NEGATIVE_INFINITY;
        double lowTemp   = Double.POSITIVE_INFINITY;
        int    highIndex = 0;
        int    lowIndex  = 0;

        System.out.println("\n============================================");
        System.out.println("         Yearly Temperature Report          ");
        System.out.println("============================================");

        // For-loop: iterate all 12 months
        for (int i = 0; i < months.length; i++) {
            System.out.printf("  %-12s:  %5.1f F%n", months[i], avgTemps[i]);

            totalSum += avgTemps[i];   // accumulate for yearly average

            // Track highest monthly average
            if (avgTemps[i] > highTemp) {
                highTemp  = avgTemps[i];
                highIndex = i;
            }

            // Track lowest monthly average
            if (avgTemps[i] < lowTemp) {
                lowTemp  = avgTemps[i];
                lowIndex = i;
            }
        }

        double yearlyAverage = totalSum / months.length;

        System.out.println("--------------------------------------------");
        System.out.printf("  Yearly Average  :  %.1f F%n", yearlyAverage);
        System.out.printf("  Highest Month   :  %s (%.1f F)%n",
                          months[highIndex], highTemp);
        System.out.printf("  Lowest  Month   :  %s (%.1f F)%n%n",
                          months[lowIndex],  lowTemp);
    } // end printYearReport

} // end class MonthlyTemperatures
