package com.example;

import java.util.Scanner;
import java.util.InputMismatchException;

public class EmployeeController {

    private final EmployeeDao employeeDao;

    public EmployeeController(EmployeeDao employeeDao) {
        this.employeeDao = employeeDao;
    }

    public void start(){

        boolean running = true;

        while(running){
            System.out.println("");
            displayMenu();
            Scanner keyboard = new Scanner(System.in);
            System.out.print("Enter choice: ");
            String choice = keyboard.nextLine();

            switch(choice){
                case "1":
                    System.out.println("Income Calculator");
                    calculateIncome();
                    break;
                case "2":
                    System.out.println("Team Divison");
                    calculateTeamDivision();
                    break;
                case "3":
                    System.out.println("View Employee");
                    viewEmployee();
                    break;
                case "0":
                    System.out.println("End!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice!");
                    break;
            }
        }
    }

    public void displayMenu(){

        System.out.println("LYNX Software Systems");
        System.out.println("Enter 1(Income calculator), 2(Team division), 3(View Employee), 0(Exit)");
    }

    public void calculateIncome(){

        Scanner keyboard = new Scanner(System.in);
        System.out.print("Hours worked: ");
        String hours = keyboard.nextLine();

        // NumberFormatException handling: Integer.parseInt() throws a
        // NumberFormatException if the user enters letters for hours
        // worked instead of a number. The try/catch catches that
        // exception, displays a descriptive message, and returns to
        // the menu instead of crashing the program.
        int hoursConverted;
        try {
            hoursConverted = Integer.parseInt(hours);
        }
        catch (NumberFormatException e) {
            System.out.println("Hours worked must be a number!");
            return;
        }

        System.out.print("Hourly pay: ");

        // InputMismatchException handling: nextDouble() throws an
        // InputMismatchException if the user enters letters for hourly
        // pay instead of a number. The try/catch catches that
        // exception, displays a descriptive message, and returns to
        // the menu instead of crashing the program.
        double pay;
        try {
            pay = keyboard.nextDouble();
        }
        catch (InputMismatchException e) {
            System.out.println("Hourly pay must be a number!");
            return;
        }

        double result = hoursConverted * pay;
        System.out.println("Total: $" + result);

    }

    public void calculateTeamDivision(){
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter number of groups for 100 employes: ");

        // InputMismatchException handling: nextInt() throws an
        // InputMismatchException if the user enters letters for the
        // number of groups instead of a number. It is caught below so
        // a descriptive message is displayed instead of a crash.
        //
        // ArithmeticException handling: dividing 100 by the number of
        // groups throws an ArithmeticException if the user enters 0
        // groups. It is caught below so a descriptive message is
        // displayed instead of a crash, and the program returns to
        // the menu in both cases.
        try {
            int groups = keyboard.nextInt();
            int result = 100 / groups;
            System.out.println(result + " people per group!");
        }
        catch (InputMismatchException e) {
            System.out.println("Group must be a number!");
        }
        catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero!");
        }
    }

    public void viewEmployee(){

        // NullPointerException handling: employee is null, so calling
        // getName() on it throws a NullPointerException. The try/catch
        // catches that exception and displays the customer support
        // message instead of crashing the program.
        try {
            Employee employee = null;
            employee.getName();
        }
        catch (NullPointerException e) {
            System.out.println("Please contact customer support for this error!");
        }
    }
}
