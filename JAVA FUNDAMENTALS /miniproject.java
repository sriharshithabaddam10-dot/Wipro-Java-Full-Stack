package wiproprojects;

import java.util.Scanner;

public class miniproject {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] emp = new String[4];
        double[] salary = new double[3];

        System.out.print("Enter Employee ID: ");
        emp[0] = sc.nextLine();

        System.out.print("Enter Employee Name: ");
        emp[1] = sc.nextLine();

        System.out.print("Enter Department: ");
        emp[2] = sc.nextLine();

        System.out.print("Enter Designation: ");
        emp[3] = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        salary[0] = sc.nextDouble();

        System.out.print("Enter HRA: ");
        salary[1] = sc.nextDouble();

        System.out.print("Enter DA: ");
        salary[2] = sc.nextDouble();

        double gross = salary[0] + salary[1] + salary[2];
        double tax;

        if (gross >= 100000)
            tax = gross * 0.20;
        else if (gross >= 50000)
            tax = gross * 0.10;
        else
            tax = gross * 0.05;

        double net = gross - tax;

        System.out.println("\n=========== EMPLOYEE DETAILS ===========");
        System.out.println("Employee ID   : " + emp[0]);
        System.out.println("Employee Name : " + emp[1]);
        System.out.println("Department    : " + emp[2]);
        System.out.println("Designation   : " + emp[3]);
        System.out.println("----------------------------------------");
        System.out.println("Basic Salary  : " + salary[0]);
        System.out.println("HRA           : " + salary[1]);
        System.out.println("DA            : " + salary[2]);
        System.out.println("Gross Salary  : " + gross);
        System.out.println("Tax           : " + tax);
        System.out.println("Net Salary    : " + net);

        sc.close();
    }
}