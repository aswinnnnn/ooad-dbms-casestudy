package com.kbms.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.kbms.entity.Employee;

public class EmployeeDAOImpl implements EmployeeDAO {
    @Override
    public void insertEmployee(Connection connection, Employee employee) {
        try {
            String query = "insert into Employees(name,email,role,created_at) values(?,?,?,now())";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, employee.getName());
            ps.setString(2, employee.getEmail());
            ps.setString(3, employee.getRole());
            ps.executeUpdate();
            System.out.println("Employee inserted successfully.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public List<Employee> getAllEmployees(Connection connection) {
        List<Employee> employees = new ArrayList<>();
        try {
            String query = "SELECT * FROM Employees";
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                Employee emp = new Employee(
                    rs.getInt("employee_id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("role"),
                    rs.getTimestamp("created_at").toLocalDateTime()
                );
                employees.add(emp);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return employees;
    }
}
