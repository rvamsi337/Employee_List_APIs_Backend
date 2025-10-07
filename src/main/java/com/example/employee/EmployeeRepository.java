// Write your code here
package com.example.employee;

import com.example.employee.Employee;
import java.util.*;

public interface EmployeeRepository {
    ArrayList<Employee> employeesList();

    Employee addEmployee(Employee employee);

    Employee employeeRequested(int employeeId);

    Employee updateEmployee(int employeeId, Employee employee);

    void deleteEmployee(int employeeId);

}