/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.finals;

public class MaximumPowerTransfer {

    // PRIVATE ATTRIBUTES - ENCAPSULATION
    private double theveninVoltage;
    private double theveninResistance;
    private double loadResistance;

    // DEFAULT CONSTRUCTOR
    public MaximumPowerTransfer() {
        this(12.0, 100.0, 100.0);
    }

    // PARAMETERIZED CONSTRUCTOR
    public MaximumPowerTransfer(double theveninVoltage,
                                double theveninResistance,
                                double loadResistance) {

        // VALIDATE ALL VALUES BEFORE ASSIGNMENT
        if (!isValidPositiveValue(theveninVoltage)) {
            throw new IllegalArgumentException(
                    "Thevenin voltage must be finite and greater than zero.");
        }

        if (!isValidPositiveValue(theveninResistance)) {
            throw new IllegalArgumentException(
                    "Thevenin resistance must be finite and greater than zero.");
        }

        if (!isValidPositiveValue(loadResistance)) {
            throw new IllegalArgumentException(
                    "Load resistance must be finite and greater than zero.");
        }

        // ASSIGN VALUES ONLY AFTER ALL VALIDATIONS PASS
        this.theveninVoltage = theveninVoltage;
        this.theveninResistance = theveninResistance;
        this.loadResistance = loadResistance;
    }

    // VALIDATION HELPER METHOD
    private static boolean isValidPositiveValue(double value) {
        return Double.isFinite(value) && value > 0;
    }

    // SETTERS
    public boolean setTheveninVoltage(double theveninVoltage) {

        if (!isValidPositiveValue(theveninVoltage)) {
            return false;
        }

        this.theveninVoltage = theveninVoltage;
        return true;
    }

    public boolean setTheveninResistance(double theveninResistance) {

        if (!isValidPositiveValue(theveninResistance)) {
            return false;
        }

        this.theveninResistance = theveninResistance;
        return true;
    }

    public boolean setLoadResistance(double loadResistance) {

        if (!isValidPositiveValue(loadResistance)) {
            return false;
        }

        this.loadResistance = loadResistance;
        return true;
    }

    // GETTERS
    public double getTheveninVoltage() {
        return theveninVoltage;
    }

    public double getTheveninResistance() {
        return theveninResistance;
    }

    public double getLoadResistance() {
        return loadResistance;
    }

    // 1. CALCULATE LOAD CURRENT
    public double calculateLoadCurrent() {
        return theveninVoltage
                / (theveninResistance + loadResistance);
    }

    // 2. CALCULATE LOAD VOLTAGE
    public double calculateLoadVoltage() {
        return calculateLoadCurrent() * loadResistance;
    }

    // 3. CALCULATE LOAD POWER
    public double calculateLoadPower() {

        double totalResistance =
                theveninResistance + loadResistance;

        return (theveninVoltage * theveninVoltage
                * loadResistance)
                / (totalResistance * totalResistance);
    }

    // 4. CALCULATE THEORETICAL MAXIMUM POWER
    public double calculateMaximumPower() {
        return (theveninVoltage * theveninVoltage)
                / (4.0 * theveninResistance);
    }

    // 5. CALCULATE POWER TRANSFER PERCENTAGE
    public double calculatePowerTransferPercentage() {
        return (calculateLoadPower()
                / calculateMaximumPower()) * 100.0;
    }

    // 6. CHECK MAXIMUM POWER TRANSFER CONDITION
    public boolean isAtMaximumPowerCondition() {

        double tolerance = 1.0e-9
                * Math.max(1.0, Math.abs(theveninResistance));

        return Math.abs(loadResistance - theveninResistance)
                <= tolerance;
    }

    // 7. PARAMETRIC SWEEP
    public double[][] calculatePowerSweep() {

        double[] multipliers = {
            0.25, 0.50, 0.75, 1.00,
            1.25, 1.50, 1.75, 2.00
        };

        double[][] results = new double[multipliers.length][5];

        double maximumPower = calculateMaximumPower();

        for (int i = 0; i < multipliers.length; i++) {

            double sweptRL =
                    theveninResistance * multipliers[i];

            double totalResistance =
                    theveninResistance + sweptRL;

            double current =
                    theveninVoltage / totalResistance;

            double loadVoltage =
                    current * sweptRL;

            double loadPower =
                    current * current * sweptRL;

            double percentage =
                    (loadPower / maximumPower) * 100.0;

            results[i][0] = sweptRL;
            results[i][1] = current;
            results[i][2] = loadVoltage;
            results[i][3] = loadPower;
            results[i][4] = percentage;
        }

        return results;
    }
}
