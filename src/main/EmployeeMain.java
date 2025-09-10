package main;
import bean.Employee;

import java.util.Scanner;

public class EmployeeMain {
    public static void main(String[] args) {
        // declare an array of Employee
        //datatype[] arrayName = new datatype[size]
        Employee[] employeeArray = new Employee[5];
        Scanner scanner = new Scanner(System.in);
        Employee obj;
        for (int i = 0; i < employeeArray.length; i++) {
            System.out.println("Enter employee details");
            System.out.println("enter employee id");
            int id = scanner.nextInt();
            System.out.println("enter employee name");
            scanner.nextLine();
            String name = scanner.nextLine();
            System.out.println("Enter employee email");
            String email = scanner.nextLine();
            System.out.println("ENter employee salary");
            double salary = scanner.nextDouble();

            //create employee object with the given values
            obj = new Employee(id, name, email, salary);
            employeeArray[i] = obj;
        }

        for (int i = 0; i < employeeArray.length; i++) {

           employeeArray[i].displayEmployee();
        }
    }
}
