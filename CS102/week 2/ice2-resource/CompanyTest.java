import java.util.Scanner;
public class CompanyTest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); 
        //create company object
        Company company = new Company("UMS");

        //add new employee to the company and the spouse
        company.addEmployee(new Employee ("John", 5, 2500.0, 'M', new Spouse("Kate", 37)));

        //print the company total salary
        System.out.println("Total salary(before): $" + company.getAllEmployeesSalary());
        
        System.out.println("");

        //prompt user to add new employee
        System.out.print("Enter ID: ");
        int id = scanner.nextInt();

        System.out.print("Enter name: ");
        String name = scanner.next();

        System.out.print("Enter salary: ");
        double salary = scanner.nextDouble();

        System.out.print("Enter gender: ");
        char gender = scanner.next().charAt(0);

        //add the new user inputted employee to the company
        company.addEmployee(new Employee(name, id, salary, gender));

        System.out.println("");

        //print the new total salary of the company
        System.out.println("Total salary(after addition): $" + company.getAllEmployeesSalary());

        System.out.println("");

        //print the employee with an ID of 4
        // Employee employee4 = company.getEmployee(4);
        // if (employee4.getSpouse() != null) {
        //     System.out.println("Name :" + employee4.getName() + " Salary : $" + employee4.getSalary() + " Status: Married");
        //     System.out.println("Spouse Name: " + employee4.getSpouse().getName());
        // } else if (employee4.getSpouse() == null) {
        //     System.out.println("Name :" + employee4.getName() + " Salary : $" + employee4.getSalary() + " Status: Single");
        // }

        // //print the employee with an ID of 5
        // Employee employee5 = company.getEmployee(5);
        // if (employee5.getSpouse() != null) {
        //     System.out.println("Name :" + employee5.getName() + " Salary : $" + employee5.getSalary() + " Status: Married");
        //     System.out.println("Spouse's Name: " + employee5.getSpouse().getName());
        // } else if (employee5.getSpouse() == null) {
        //     System.out.println("Name :" + employee5.getName() + " Salary : $" + employee5.getSalary() + " Status: Single");
        // }

        //this will call the static method to check the employee
        checkEmployee(company, 4);
        checkEmployee(company, 5);
    }

    //this will replace the getemployee method with static method
    public static void checkEmployee(Company comp, int id) {
        Employee employee = comp.getEmployee(id);
        if (employee.getSpouse() != null) {
            System.out.println("Name :" + employee.getName() + " Salary : $" + employee.getSalary() + " Status: Married");
            System.out.println("Spouse's Name: " + employee.getSpouse().getName());
            System.out.println("");
        } else if (employee.getSpouse() == null) {
            System.out.println("Name :" + employee.getName() + " Salary : $" + employee.getSalary() + " Status: Single");
            System.out.println("");
        }
    }
}
