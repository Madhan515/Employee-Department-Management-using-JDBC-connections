package EmployeeDepartmentManagement;



public class Main {

    public static void main(String[] args) {

        EmployeeDAO dao = new EmployeeDAO();

        // Create Department objects
        Department d1 = new Department(1, "Development");
        Department d2 = new Department(2, "Testing");
        Department d3 = new Department(3, "Management");

        // Create Employee objects
        Developer dev = new Developer(
            101, "Arun", 50000, d1
        );

        Tester tester = new Tester(
            102, "Kumar", 40000, d2
        );

        Manager manager = new Manager(
            103, "Rahul", 80000, d3
        );

        // INSERT employees
        dao.insertEmployee(dev, "Developer");
        dao.insertEmployee(tester, "Tester");
        dao.insertEmployee(manager, "Manager");

        // SELECT employees department-wise
        dao.displayEmployeesDepartmentWise();

        // SEARCH employee by ID
        dao.searchEmployee(101);

        // JOIN employee names with department names
        dao.displayEmployeeDepartmentNames();

        // POLYMORPHISM - Calculate bonuses
        System.out.println("\n----- EMPLOYEE BONUS DETAILS -----");

        Employee[] employees = {dev, tester, manager};

        for (Employee e : employees) {

            System.out.println("\nEmployee: " +
                    e.getEmployeeName());

            System.out.println("Salary: " +
                    e.getSalary());

            System.out.println("Bonus: " +
                    e.calculateBonus());
        }
    }
}
