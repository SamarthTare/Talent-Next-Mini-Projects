class Project1 {

    // An inner class to represent an Employee, making the code cleaner.
    static class Employee {
        int empNo;
        String empName;
        char designationCode;
        String department;
        int basic;
        int hra;
        int it;

        // Constructor to initialize an Employee object
        public Employee(int empNo, String empName, char designationCode, String department, int basic, int hra, int it) {
            this.empNo = empNo;
            this.empName = empName;
            this.designationCode = designationCode;
            this.department = department;
            this.basic = basic;
            this.hra = hra;
            this.it = it;
        }
    }

    public static void main(String[] args) {
        // 1. Check if a command-line argument was provided.
        if (args.length == 0) {
            System.out.println("Usage: java Project1 <Employee ID>");
            return; // Exit if no ID is given
        }

        int searchId;
        // 2. Parse the employee ID from string to integer.
        try {
            searchId = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Invalid Employee ID format. Please enter a number.");
            return;
        }

        // 3. Initialize the employee data in an array of Employee objects.
        Employee[] employees = {
            new Employee(1001, "Ashish", 'e', "R&D", 20000, 8000, 3000),
            new Employee(1002, "Sushma", 'c', "PM", 30000, 12000, 9000),
            new Employee(1003, "Rahul", 'k', "Acct", 10000, 8000, 1000),
            new Employee(1004, "Chahat", 'r', "Front Desk", 12000, 6000, 2000),
            new Employee(1005, "Ranjan", 'm', "Engg", 50000, 20000, 20000),
            new Employee(1006, "Suman", 'e', "Manufacturing", 23000, 9000, 4400),
            new Employee(1007, "Tanmay", 'c', "PM", 29000, 12000, 10000)
        };

        // 4. Search for the employee by the given ID.
        Employee foundEmployee = null;
        for (Employee emp : employees) {
            if (emp.empNo == searchId) {
                foundEmployee = emp;
                break; // Stop searching once found
            }
        }

        // 5. If an employee was found, calculate details and print them.
        if (foundEmployee != null) {
            int da = 0;
            String designationName = "";

            // Use a switch-case to find the DA and Designation Name
            switch (foundEmployee.designationCode) {
                case 'e':
                    da = 20000;
                    designationName = "Engineer";
                    break;
                case 'c':
                    da = 32000;
                    designationName = "Consultant";
                    break;
                case 'k':
                    da = 12000;
                    designationName = "Clerk";
                    break;
                case 'r':
                    da = 15000;
                    designationName = "Receptionist";
                    break;
                case 'm':
                    da = 40000;
                    designationName = "Manager";
                    break;
                default:
                    // This case handles any unexpected designation codes.
                    System.out.println("Invalid Designation Code.");
                    return;
            }

            // Calculate the total salary
            int salary = foundEmployee.basic + foundEmployee.hra + da - foundEmployee.it;

            // Print the output in the required format
            System.out.println("Emp No.\tEmp Name\tDepartment\tDesignation\tSalary");
            System.out.printf("%d\t%s\t\t%s\t\t%s\t%d\n",
                    foundEmployee.empNo,
                    foundEmployee.empName,
                    foundEmployee.department,
                    designationName,
                    salary);

        } else {
            // 6. If no employee was found, print the "not found" message.
            System.out.println("There is no employee with empid : " + searchId);
        }
    }
}
