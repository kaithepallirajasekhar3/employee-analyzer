package com.company.service;
import com.company.model.Employee;import java.util.*;
public class SalaryAnalyzer {
    public static void analyze(Map<Integer,Employee> map){
        System.out.println("=== Managers earning LESS ===");
        for(Employee m:map.values()){
            if(m.getSubordinates().isEmpty())continue;
            double avg=m.getSubordinates().stream().mapToDouble(Employee::getSalary).average().orElse(0);
            double min=avg*1.2;
            if(m.getSalary()<min)System.out.println(m.getFullName()+" underpaid by "+(min-m.getSalary()));
        }
        System.out.println("\n=== Managers earning MORE ===");
        for(Employee m:map.values()){
            if(m.getSubordinates().isEmpty())continue;
            double avg=m.getSubordinates().stream().mapToDouble(Employee::getSalary).average().orElse(0);
            double max=avg*1.5;
            if(m.getSalary()>max)System.out.println(m.getFullName()+" overpaid by "+(m.getSalary()-max));
        }
    }
}
