import java.sql.*;
import java.util.*;

public class EmployeeManager {

    HashMap<Integer, Employee> employees =
            new HashMap<>();

    // Load Employees
    public void loadEmployees() {

        String sql = "SELECT * FROM employees";

        try(Connection con =
                    DBConnection.getConnection();
            Statement st =
                    con.createStatement();
            ResultSet rs =
                    st.executeQuery(sql)) {

            while(rs.next()) {

                Employee emp =
                    new Employee(
                        rs.getInt("employee_id"),
                        rs.getString("employee_name"),
                        rs.getString("department"),
                        rs.getDouble("salary"));

                employees.put(
                    emp.getEmployeeId(),
                    emp);
            }

            System.out.println(
                "Employees Loaded");

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    // Display using entrySet
    public void displayEmployees() {

        System.out.println(
            "\nEmployee Records");

        for(Map.Entry<Integer,Employee> entry :
                employees.entrySet()) {

            Employee emp =
                    entry.getValue();

            System.out.println(
                entry.getKey() + " "
                + emp.getEmployeeName()
                + " "
                + emp.getDepartment()
                + " "
                + emp.getSalary());
        }
    }

    // Search using get()
    public void searchEmployee(int id) {

        Employee emp =
                employees.get(id);

        if(emp != null) {

            System.out.println(
                "\nEmployee Found");

            System.out.println(
                emp.getEmployeeId() + " "
                + emp.getEmployeeName()
                + " "
                + emp.getDepartment()
                + " "
                + emp.getSalary());
        }
        else {

            System.out.println(
                "Employee Not Found");
        }
    }

    // containsKey()
    public void checkEmployee(int id) {

        if(employees.containsKey(id)) {

            System.out.println(
                "Employee ID Exists");
        }
        else {

            System.out.println(
                "Employee ID Not Found");
        }
    }

    // Update Salary
    public void updateSalary(
            int id,
            double newSalary) {

        String sql =
        "UPDATE employees SET salary=? WHERE employee_id=?";

        try(Connection con =
                    DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement(sql)) {

            ps.setDouble(1,newSalary);
            ps.setInt(2,id);

            int rows =
                    ps.executeUpdate();

            if(rows > 0) {

                Employee emp =
                        employees.get(id);

                if(emp != null) {
                    emp.setSalary(newSalary);
                }

                System.out.println(
                    "Salary Updated");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    // Remove Employee
    public void removeEmployee(int id) {

        String sql =
        "DELETE FROM employees WHERE employee_id=?";

        try(Connection con =
                    DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement(sql)) {

            ps.setInt(1,id);

            int rows =
                    ps.executeUpdate();

            if(rows > 0) {

                employees.remove(id);

                System.out.println(
                    "Employee Removed");
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    // Department Wise
    public void displayDepartment(
            String dept) {

        System.out.println(
            "\nDepartment : " + dept);

        for(Employee emp :
                employees.values()) {

            if(emp.getDepartment()
                  .equalsIgnoreCase(dept)) {

                System.out.println(
                    emp.getEmployeeName()
                    + " "
                    + emp.getSalary());
            }
        }
    }
}