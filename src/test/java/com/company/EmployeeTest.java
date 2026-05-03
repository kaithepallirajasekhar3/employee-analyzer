package com.company;

import com.company.model.Employee;
import com.company.service.EmployeeService;
import com.company.service.HierarchyAnalyzer;
import com.company.service.SalaryAnalyzer;
import org.junit.jupiter.api.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

public class EmployeeTest {

    private final ByteArrayOutputStream out = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setup() {
        System.setOut(new PrintStream(out));
    }

    @AfterEach
    void cleanup() {
        System.setOut(originalOut);
        out.reset();
    }

    //  Hierarchy build test
    @Test
    void shouldBuildHierarchyCorrectly() {
        Employee ceo = new Employee(1, "A", "CEO", 100000, null);
        Employee emp = new Employee(2, "B", "Emp", 50000, 1);

        Map<Integer, Employee> map = Map.of(1, ceo, 2, emp);

        EmployeeService.buildHierarchy(map);

        assertEquals(ceo, emp.getManager());
        assertTrue(ceo.getSubordinates().contains(emp));
    }

    //  Underpaid manager test
    @Test
    void shouldDetectUnderpaidManager() {
        Employee manager = new Employee(1, "A", "M", 45000, null);
        Employee emp = new Employee(2, "B", "E", 50000, 1);

        Map<Integer, Employee> map = Map.of(1, manager, 2, emp);

        EmployeeService.buildHierarchy(map);
        SalaryAnalyzer.analyze(map);

        String output = out.toString();

        assertTrue(output.contains("underpaid"));
        assertTrue(output.contains(manager.getFullName()));
    }

    //  Overpaid manager test
    @Test
    void shouldDetectOverpaidManager() {
        Employee manager = new Employee(1, "A", "M", 100000, null);
        Employee emp = new Employee(2, "B", "E", 40000, 1);

        Map<Integer, Employee> map = Map.of(1, manager, 2, emp);

        EmployeeService.buildHierarchy(map);
        SalaryAnalyzer.analyze(map);

        String output = out.toString();

        assertTrue(output.contains("overpaid"));
        assertTrue(output.contains(manager.getFullName()));
    }

    //  No violation case
    @Test
    void shouldNotPrintAnythingWhenValid() {
        Employee manager = new Employee(1, "A", "M", 60000, null);
        Employee emp = new Employee(2, "B", "E", 50000, 1);

        Map<Integer, Employee> map = Map.of(1, manager, 2, emp);

        EmployeeService.buildHierarchy(map);
        SalaryAnalyzer.analyze(map);

        String output = out.toString();

        assertFalse(output.contains("underpaid"));
        assertFalse(output.contains("overpaid"));
    }

    //  Long reporting chain test
    @Test
    void shouldDetectLongReportingChain() {
        Employee a = new Employee(1,"A","",0,null);
        Employee b = new Employee(2,"B","",0,1);
        Employee c = new Employee(3,"C","",0,2);
        Employee d = new Employee(4,"D","",0,3);
        Employee e = new Employee(5,"E","",0,4);
        Employee f = new Employee(6,"F","",0,5);

        Map<Integer, Employee> map = Map.of(
                1,a,2,b,3,c,4,d,5,e,6,f
        );

        EmployeeService.buildHierarchy(map);
        HierarchyAnalyzer.analyze(map);

        String output = out.toString();

        assertTrue(output.contains("exceeds"));
        assertTrue(output.contains(f.getFullName()));
    }

    //  Valid hierarchy
    @Test
    void shouldNotFlagValidHierarchy() {
        Employee a = new Employee(1,"A","",0,null);
        Employee b = new Employee(2,"B","",0,1);
        Employee c = new Employee(3,"C","",0,2);

        Map<Integer, Employee> map = Map.of(1,a,2,b,3,c);

        EmployeeService.buildHierarchy(map);
        HierarchyAnalyzer.analyze(map);

        String output = out.toString();

        assertFalse(output.contains("exceeds"));
    }
}