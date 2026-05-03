package com.company.service;
import com.company.model.Employee;import java.util.Map;
public class EmployeeService {
    public static void buildHierarchy(Map<Integer,Employee> map){
        for(Employee e:map.values()){
            if(e.getManagerId()!=null){
                Employee m=map.get(e.getManagerId());
                e.setManager(m);m.addSubordinate(e);
            }
        }
    }
}
