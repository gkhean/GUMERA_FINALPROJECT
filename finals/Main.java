/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.finals;
import java.util.Scanner;
/**
 *
 * @author User
 */
public class Finals {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        printHeader();

        // GET CIRCUIT INPUTS
        double voltage = readPositiveDouble(
                input, "Enter Thevenin Voltage Vth (V): ");

        double rth = readPositiveDouble(
                input, "Enter Thevenin Resistance Rth (Ohms): ");

        double rl = readPositiveDouble(
                input, "Enter Load Resistance RL (Ohms): ");

        // CREATE SOLVER OBJECT
        MaximumPowerTransfer simulator =
                new MaximumPowerTransfer(voltage, rth, rl);

        // DISPLAY ENGINEERING RESULTS
        printResults(simulator);

        // DISPLAY PARAMETRIC SWEEP
        printPowerSweep(simulator);

        input.close();

        System.out.println("\nSimulation completed successfully!");
    }


    private static void printHeader() {

        
        System.out.println("       MAXIMUM POWER TRANSFER THEOREM");
        System.out.println("                 SIMULATOR");
        System.out.println("              KHEAN A. GUMERA");

           }

    //INPUT VALIDATION 

    private static double readPositiveDouble(
            Scanner input, String prompt) {

        while (true) {

            System.out.print(prompt);

            // Check if input is numeric
            if (!input.hasNextDouble()) {

                String invalidInput = input.next();

                System.out.println(
                        "Error: '" + invalidInput
                        + "' is not a valid number. Try again.");

                continue;
            }

            double value = input.nextDouble();

            // Reject zero, negative, NaN, and infinity
            if (!Double.isFinite(value) || value <= 0) {

                System.out.println(
                        "Error: Please enter a finite value greater than zero.");

                continue;
            }

            return value;
        }
    }

    //DISPLAY RESULTS

    private static void printResults(
            MaximumPowerTransfer simulator) {

        System.out.println("\nCURRENT CIRCUIT RESULTS");

        System.out.printf(
                "Thevenin Voltage (Vth)      : %.4f V%n",
                simulator.getTheveninVoltage());

        System.out.printf(
                "Thevenin Resistance (Rth)   : %.4f Ohms%n",
                simulator.getTheveninResistance());

        System.out.printf(
                "Load Resistance (RL)        : %.4f Ohms%n",
                simulator.getLoadResistance());

        System.out.printf(
                "Load Current (I)            : %.6f A%n",
                simulator.calculateLoadCurrent());

        System.out.printf(
                "Load Voltage (VL)           : %.6f V%n",
                simulator.calculateLoadVoltage());

        System.out.printf(
                "Load Power (PL)             : %.6f W%n",
                simulator.calculateLoadPower());

        System.out.printf(
                "Maximum Power (Pmax)        : %.6f W%n",
                simulator.calculateMaximumPower());

        System.out.printf(
                "Power Transfer Percentage   : %.2f%%%n",
                simulator.calculatePowerTransferPercentage());

        if (simulator.isAtMaximumPowerCondition()) {

            System.out.println(
                    "RESULT: Maximum power transfer condition satisfied.");

            System.out.println("RL is equal to Rth.");

        } else if (simulator.getLoadResistance()
                < simulator.getTheveninResistance()) {

            System.out.println(
                    "RESULT: RL is below Rth. Maximum power is not reached.");

        } else {

            System.out.println(
                    "RESULT: RL is above Rth. Maximum power is not reached.");
        }

    }

    // PARAMETRIC SWEEP TABLE

    private static void printPowerSweep(
            MaximumPowerTransfer simulator) {

        double[][] results = simulator.calculatePowerSweep();

        System.out.println("\nPARAMETRIC SWEEP");

        System.out.printf("Fixed Vth: %.4f V%n",
                simulator.getTheveninVoltage());

        System.out.printf("Fixed Rth: %.4f Ohms%n",
                simulator.getTheveninResistance());


        System.out.printf(
                "%12s %12s %12s %12s %12s%n",
                "RL (Ohms)",
                "Current (A)",
                "Voltage (V)",
                "Power (W)",
                "Pmax (%)");

        for (int i = 0; i < results.length; i++) {

            System.out.printf(
                    "%12.2f %12.5f %12.5f %12.5f %11.2f%%%n",
                    results[i][0],
                    results[i][1],
                    results[i][2],
                    results[i][3],
                    results[i][4]);
        }


        System.out.printf(
                "Maximum Power: %.6f W%n",
                simulator.calculateMaximumPower());

        System.out.printf(
                "Maximum power occurs when RL = Rth = %.4f Ohms.%n",
                simulator.getTheveninResistance());
    }
}
