/*
 * Name: Dustin Peukert
 * Date: 5/3/26
 *
 * This class handles database operations for Employee records.
 * It creates the Employees table and performs CRUD operations.
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class EmployeeDb {

    public static boolean createTable(Connection conn) {
        String sql =
            "CREATE TABLE IF NOT EXISTS Employees (\n"
            + " EmployeeId integer PRIMARY KEY\n"
            + ",FirstName varchar(30)\n"
            + ",LastName varchar(30)\n"
            + ",Department varchar(30)\n"
            + ",PhoneNumber varchar(20)\n"
            + ",EmailAddress varchar(50)\n"
            + ",EmployeeType varchar(20)\n"
            + ",HourlyRate real\n"
            + ",HoursWorked real\n"
            + ",AnnualSalary real\n"
            + ",CommissionRate real\n"
            + ",TotalSales real);";

        System.out.println(sql);

        try {
            Statement stmt = conn.createStatement();
            stmt.execute(sql);
            return true;
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return false;
        }
    }

    public static void addEmployee(Connection conn, Employee employee) {
        String sql =
            "INSERT INTO Employees(EmployeeId, FirstName, LastName, Department, "
            + "PhoneNumber, EmailAddress, EmployeeType, HourlyRate, HoursWorked, "
            + "AnnualSalary, CommissionRate, TotalSales) "
            + "VALUES(?,?,?,?,?,?,?,?,?,?,?,?)";

        try {
            PreparedStatement pst = conn.prepareStatement(sql);
            setEmployeeValues(pst, employee);
            pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void updateEmployee(Connection conn, Employee employee) {
        String sql =
            "UPDATE Employees SET FirstName=?, LastName=?, Department=?, "
            + "PhoneNumber=?, EmailAddress=?, EmployeeType=?, HourlyRate=?, "
            + "HoursWorked=?, AnnualSalary=?, CommissionRate=?, TotalSales=? "
            + "WHERE EmployeeId=?";

        try {
            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, employee.getFirstName());
            pst.setString(2, employee.getLastName());
            pst.setString(3, employee.getDepartment());
            pst.setString(4, employee.getContactInfo().getPhoneNumber());
            pst.setString(5, employee.getContactInfo().getEmailAddress());
            pst.setString(6, getEmployeeType(employee));
            pst.setDouble(7, getHourlyRate(employee));
            pst.setDouble(8, getHoursWorked(employee));
            pst.setDouble(9, getAnnualSalary(employee));
            pst.setDouble(10, getCommissionRate(employee));
            pst.setDouble(11, getTotalSales(employee));
            pst.setInt(12, employee.getEmployeeId());

            pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void deleteEmployee(Connection conn, int employeeId) {
        String sql = "DELETE FROM Employees WHERE EmployeeId=?";

        try {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, employeeId);
            pst.executeUpdate();
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public static ArrayList<Employee> getAllEmployees(Connection conn) {
        ArrayList<Employee> employees = new ArrayList<Employee>();
        String sql = "SELECT * FROM Employees";

        try {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            while (rs.next()) {
                employees.add(buildEmployee(rs));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return employees;
    }

    public static Employee getEmployee(Connection conn, int employeeId) {
        Employee employee = new HourlyEmployee(employeeId, "Not", "Found");
        String sql = "SELECT * FROM Employees WHERE EmployeeId=?";

        try {
            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, employeeId);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                employee = buildEmployee(rs);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }

        return employee;
    }

    private static void setEmployeeValues(PreparedStatement pst, Employee employee)
    throws SQLException {
        pst.setInt(1, employee.getEmployeeId());
        pst.setString(2, employee.getFirstName());
        pst.setString(3, employee.getLastName());
        pst.setString(4, employee.getDepartment());
        pst.setString(5, employee.getContactInfo().getPhoneNumber());
        pst.setString(6, employee.getContactInfo().getEmailAddress());
        pst.setString(7, getEmployeeType(employee));
        pst.setDouble(8, getHourlyRate(employee));
        pst.setDouble(9, getHoursWorked(employee));
        pst.setDouble(10, getAnnualSalary(employee));
        pst.setDouble(11, getCommissionRate(employee));
        pst.setDouble(12, getTotalSales(employee));
    }

    private static Employee buildEmployee(ResultSet rs) throws SQLException {
        ContactInfo contactInfo = new ContactInfo(
            rs.getString("PhoneNumber"),
            rs.getString("EmailAddress")
        );

        String type = rs.getString("EmployeeType");

        if (type.equals("Hourly")) {
            return new HourlyEmployee(
                rs.getInt("EmployeeId"),
                rs.getString("FirstName"),
                rs.getString("LastName"),
                rs.getString("Department"),
                contactInfo,
                rs.getDouble("HourlyRate"),
                rs.getDouble("HoursWorked")
            );
        } else if (type.equals("Salaried")) {
            return new SalariedEmployee(
                rs.getInt("EmployeeId"),
                rs.getString("FirstName"),
                rs.getString("LastName"),
                rs.getString("Department"),
                contactInfo,
                rs.getDouble("AnnualSalary")
            );
        } else {
            return new CommissionEmployee(
                rs.getInt("EmployeeId"),
                rs.getString("FirstName"),
                rs.getString("LastName"),
                rs.getString("Department"),
                contactInfo,
                rs.getDouble("CommissionRate"),
                rs.getDouble("TotalSales")
            );
        }
    }

    private static String getEmployeeType(Employee employee) {
        if (employee instanceof HourlyEmployee) {
            return "Hourly";
        } else if (employee instanceof SalariedEmployee) {
            return "Salaried";
        } else {
            return "Commission";
        }
    }

    private static double getHourlyRate(Employee employee) {
        if (employee instanceof HourlyEmployee) {
            return ((HourlyEmployee) employee).getHourlyRate();
        }
        return 0.0;
    }

    private static double getHoursWorked(Employee employee) {
        if (employee instanceof HourlyEmployee) {
            return ((HourlyEmployee) employee).getHoursWorked();
        }
        return 0.0;
    }

    private static double getAnnualSalary(Employee employee) {
        if (employee instanceof SalariedEmployee) {
            return ((SalariedEmployee) employee).getAnnualSalary();
        }
        return 0.0;
    }

    private static double getCommissionRate(Employee employee) {
        if (employee instanceof CommissionEmployee) {
            return ((CommissionEmployee) employee).getCommissionRate();
        }
        return 0.0;
    }

    private static double getTotalSales(Employee employee) {
        if (employee instanceof CommissionEmployee) {
            return ((CommissionEmployee) employee).getTotalSales();
        }
        return 0.0;
    }
}