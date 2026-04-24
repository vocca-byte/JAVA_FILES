/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.yourcompany.yourproject;

import java.util.Scanner;

/**
 *
 * @author AUSTINE
 */
public class Hotel_Payroll_System {

    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the name of Employee: ");
        String name = obj.nextLine();
        System.out.println("Enter the number of day an employee has worked: ");
        int days = obj.nextInt();

        final double RATE = 1000.00;
        
        double Basic_Salary = days * RATE;
        double House_Allowance = 0.03 * Basic_Salary;
        double Medical_Allowance = 0.15 * Basic_Salary;
        double Transport_Allowance = 0.02 * Basic_Salary;

        double Gross_Salary = Basic_Salary + House_Allowance + Medical_Allowance + Transport_Allowance;

        double PAYE_Deduction = 0.05 * Gross_Salary;
        double SHIF_Deduction = 0.06 * Gross_Salary;
        double NHIF_Deduction = 0.02 * Gross_Salary;

        double Net_Pay = Gross_Salary - (PAYE_Deduction + SHIF_Deduction + NHIF_Deduction);

        System.out.println("====================================================");
        System.out.println("Employee Name: " + name);
        System.out.println("Basic Salary: " + Basic_Salary);
        System.out.println("House Allowance: " + House_Allowance);
        System.out.println("Medical Allowance: " + Medical_Allowance);
        System.out.println("Transport Allowance: " + Transport_Allowance);
        System.out.println("Gross Salary: " + Gross_Salary);
        System.out.println("PAYE Deduction: " + PAYE_Deduction);
        System.out.println("SHIF Deduction: " + SHIF_Deduction);
        System.out.println("NHIF Deduction: " + NHIF_Deduction);
        System.out.println("Net Pay: " + Net_Pay);
        System.out.println("====================================================");
    }
}
