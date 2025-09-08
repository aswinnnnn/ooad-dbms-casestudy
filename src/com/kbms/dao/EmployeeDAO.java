package com.kbms.dao;

import java.sql.Connection;
import java.util.List;
import com.kbms.entity.Employee;

public interface EmployeeDAO {
    void insertEmployee(Connection connection, Employee employee);
    List<Employee> getAllEmployees(Connection connection);
}
