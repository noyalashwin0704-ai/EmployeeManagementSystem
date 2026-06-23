package in.kce.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import in.kce.bean.Employee;
import in.kce.util.DBUtil;

public class EmployeeDAO {

    // Store Employee
    public boolean saveEmployee(Employee employee) {

        Connection connection = DBUtil.getConnection();

        if (connection == null) {
            System.out.println("Database connection failed");
            return false;
        }

        String query = "insert into employee2(empid, empname, designation) values(?,?,?)";

        try {
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, employee.getEmpId());
            ps.setString(2, employee.getEmpName());
            ps.setString(3, employee.getDesignation());

            int row = ps.executeUpdate();

            return row >= 1;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Update Employee
    public boolean updateEmployee(Employee employee) {

        Connection connection = DBUtil.getConnection();

        if (connection == null) {
            System.out.println("Database connection failed");
            return false;
        }

        String query = "update employee2 set empname=?, designation=? where empid=?";

        try {
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setString(1, employee.getEmpName());
            ps.setString(2, employee.getDesignation());
            ps.setInt(3, employee.getEmpId());

            int row = ps.executeUpdate();

            return row >= 1;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Delete Employee
    public boolean deleteEmployee(int empId) {

        Connection connection = DBUtil.getConnection();

        if (connection == null) {
            System.out.println("Database connection failed");
            return false;
        }

        String query = "delete from employee2 where empid=?";

        try {
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, empId);

            int row = ps.executeUpdate();

            return row >= 1;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // Fetch One Employee
    public Employee getEmployee(int empId) {

        Connection connection = DBUtil.getConnection();

        if (connection == null) {
            System.out.println("Database connection failed");
            return null;
        }

        String query = "select * from employee2 where empid=?";

        try {
            PreparedStatement ps = connection.prepareStatement(query);

            ps.setInt(1, empId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Employee employee = new Employee();

                employee.setEmpId(rs.getInt("empid"));
                employee.setEmpName(rs.getString("empname"));
                employee.setDesignation(rs.getString("designation"));

                return employee;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    // Fetch All Employees
    public ArrayList<Employee> getAllEmployees() {

        Connection connection = DBUtil.getConnection();

        ArrayList<Employee> list = new ArrayList<Employee>();

        if (connection == null) {
            System.out.println("Database connection failed");
            return list;
        }

        String query = "select * from employee2";

        try {
            PreparedStatement ps = connection.prepareStatement(query);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Employee employee = new Employee();

                employee.setEmpId(rs.getInt("empid"));
                employee.setEmpName(rs.getString("empname"));
                employee.setDesignation(rs.getString("designation"));

                list.add(employee);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}