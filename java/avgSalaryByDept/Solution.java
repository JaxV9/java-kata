package avgSalaryByDept;

import java.util.*;

public class Solution {
  public static void main(String[] args) {
    Salaries s = new Salaries();

    check(s.avgSalaryByDept(List.of(
        new Employee("Alice", "IT", 3000),
        new Employee("Bob", "IT", 4000),
        new Employee("Chloé", "RH", 3500),
        new Employee("David", "RH", 3700),
        new Employee("Emma", "Ventes", 5000))),
        "{Ventes=5000.0, RH=3600.0, IT=3500.0}");

    check(s.avgSalaryByDept(List.of()), "{}");

    check(s.avgSalaryByDept(List.of(
        new Employee("Alice", "IT", 3000))),
        "{IT=3000.0}");

    check(s.avgSalaryByDept(List.of(
        new Employee("A", "IT", 1000),
        new Employee("B", "IT", 1000),
        new Employee("C", "IT", 1001))),
        "{IT=1000.3333333333334}");

    check(s.avgSalaryByDept(List.of(
        new Employee("A", "RH", 2500.5),
        new Employee("B", "RH", 2499.5),
        new Employee("C", "IT", 2600),
        new Employee("D", "Ventes", 100),
        new Employee("E", "Ventes", 300),
        new Employee("F", "Ventes", 200),
        new Employee("G", "IT", 2200))),
        "{RH=2500.0, IT=2400.0, Ventes=200.0}");
  }

  static void check(Map<String, Double> result, String expected) {
    String r = result.toString();
    System.out.println((r.equals(expected) ? "OK " : "KO ")
        + "Result=" + r + " Expected=" + expected);
  }
}

record Employee(String name, String dept, double salary) {
}

record DeptSalary(String dept, double avg) {
}

class Salaries {

  Map<String, Double> avgSalaryByDept(List<Employee> employees) {

    Map<String, Double> result = new LinkedHashMap<>();
    List<DeptSalary> deptSalaries = new ArrayList<>();

    for (Employee employee : employees) {
      String currentDept = employee.dept();

      if (deptSalaries.stream().filter(salary -> salary.dept().equals(currentDept)).toList().size() > 0)
        continue;

      List<Double> salariesByDept = employees.stream().filter(em -> em.dept().equals(currentDept))
          .map(em -> em.salary()).toList();
      Double avg = 0.0;

      for (Double salaryByDept : salariesByDept) {
        avg = avg + salaryByDept;
      }
      avg = avg / salariesByDept.size();
      deptSalaries.add(new DeptSalary(currentDept, avg));
    }
    deptSalaries.sort(Comparator.comparingDouble(DeptSalary::avg).reversed());

    for (DeptSalary deptSalary : deptSalaries) {
      result.put(deptSalary.dept(), deptSalary.avg());
    }

    return result;
  };

}
