package org.example.entity;

import java.util.Objects;

public class Employee implements Comparable{
    private String name;
    private int id;
    private String role;
    private int salary;

    public int getSalary() {
        return salary;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Employee employee)) return false;
        return id == employee.id && salary == employee.salary && Objects.equals(name, employee.name) && Objects.equals(role, employee.role);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, id, role, salary);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public Employee(){}

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", role='" + role + '\'' +
                ", salary=" + salary +
                '}';
    }

    public Employee(String name, int id, String role, int salary) {
        this.name = name;
        this.id = id;
        this.role = role;
        this.salary=salary;
    }

    @Override
    public int compareTo(Object o) {
        Employee employee = (Employee) o;
        if(this.salary>employee.salary){
            return -1;
        } else if (this.salary< employee.salary) {
            return 1;
        }else {
            return 0;
        }
    }
}

