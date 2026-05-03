package com.company;

import com.company.model.Employee;
import com.company.service.*;
import com.company.util.CSVReader;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        String filePath = (args.length == 0) ? "employees.csv" : args[0];
        try {
            Map<Integer, Employee> employees = CSVReader.read(filePath);
            EmployeeService.buildHierarchy(employees);
            SalaryAnalyzer.analyze(employees);
            HierarchyAnalyzer.analyze(employees);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
