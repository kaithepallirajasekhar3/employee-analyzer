package com.company.model;
import java.util.*;
public class Employee {
    private final int id;
    private final String firstName;
    private final String lastName;
    private final double salary;
    private final Integer managerId;
    private Employee manager;
    private final List<Employee> subordinates = new ArrayList<>();
    public Employee(int id,String f,String l,double s,Integer m){this.id=id;this.firstName=f;this.lastName=l;this.salary=s;this.managerId=m;}
    public int getId(){return id;}
    public double getSalary(){return salary;}
    public Integer getManagerId(){return managerId;}
    public Employee getManager(){return manager;}
    public List<Employee> getSubordinates(){return subordinates;}
    public void setManager(Employee m){this.manager=m;}
    public void addSubordinate(Employee e){this.subordinates.add(e);}
    public String getFullName(){return firstName+" "+lastName;}
}
