package EmployeeDepartmentManagement;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmployeeDAO {

    // INSERT - Add employee
    public void insertEmployee(Employee e, String employeeType) {

        String sql = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setDouble(3, e.getSalary());
            ps.setInt(4, e.getDepartment().getDepartmentId());
            ps.setString(5, employeeType);

            ps.executeUpdate();

            System.out.println("Employee Inserted Successfully!");

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // SELECT - Display all employees department-wise
    public void displayEmployeesDepartmentWise() {

        String sql = """
            SELECT e.employeeId, e.employeeName, e.salary,
                   e.employeeType, d.departmentName
            FROM employees e
            JOIN departments d
            ON e.departmentId = d.departmentId
            ORDER BY d.departmentName
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n----- EMPLOYEES DEPARTMENT-WISE -----");

            while (rs.next()) {

                System.out.println("\nEmployee ID: " +
                        rs.getInt("employeeId"));

                System.out.println("Employee Name: " +
                        rs.getString("employeeName"));

                System.out.println("Salary: " +
                        rs.getDouble("salary"));

                System.out.println("Employee Type: " +
                        rs.getString("employeeType"));

                System.out.println("Department: " +
                        rs.getString("departmentName"));
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // SELECT - Search employee by ID
    public void searchEmployee(int employeeId) {

        String sql = """
            SELECT e.employeeId, e.employeeName, e.salary,
                   e.employeeType, d.departmentName
            FROM employees e
            JOIN departments d
            ON e.departmentId = d.departmentId
            WHERE e.employeeId = ?
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    System.out.println("\n----- EMPLOYEE FOUND -----");

                    System.out.println("Employee ID: " +
                            rs.getInt("employeeId"));

                    System.out.println("Employee Name: " +
                            rs.getString("employeeName"));

                    System.out.println("Salary: " +
                            rs.getDouble("salary"));

                    System.out.println("Employee Type: " +
                            rs.getString("employeeType"));

                    System.out.println("Department: " +
                            rs.getString("departmentName"));

                } else {
                    System.out.println("Employee Not Found!");
                }
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    // JOIN - Display employee names with department names
    public void displayEmployeeDepartmentNames() {

        String sql = """
            SELECT e.employeeName, d.departmentName
            FROM employees e
            JOIN departments d
            ON e.departmentId = d.departmentId
            """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            System.out.println("\n----- EMPLOYEE AND DEPARTMENT NAMES -----");

            while (rs.next()) {
                System.out.println(
                    rs.getString("employeeName") +
                    " - " +
                    rs.getString("departmentName")
                );
            }

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}