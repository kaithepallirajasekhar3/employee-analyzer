package com.company.service;
import com.company.model.Employee;import java.util.*;
public class HierarchyAnalyzer {
    public static void analyze(Map<Integer,Employee> map){
        System.out.println("\n=== Long Reporting Lines ===");
        for(Employee e:map.values()){
            int d=0;Employee c=e.getManager();
            while(c!=null){d++;c=c.getManager();}
            if(d>4)System.out.println(e.getFullName()+" exceeds by "+(d-4));
        }
    }
}
