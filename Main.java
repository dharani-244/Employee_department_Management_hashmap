public class Main {

    public static void main(String[] args) {

        EmployeeManager manager =
                new EmployeeManager();

        manager.loadEmployees();

        manager.displayEmployees();

        manager.searchEmployee(101);

        manager.checkEmployee(101);

        manager.updateSalary(
                101,
                60000);

        manager.displayEmployees();

        manager.displayDepartment(
                "CSE");

        manager.removeEmployee(105);

        System.out.println(
                "\nAfter Remove");

        manager.displayEmployees();
    }
}