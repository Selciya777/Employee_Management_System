package org.example;

public class Employee {
    private final int id;
    private final String name;
    private final double salary;

    public Employee(int id,String name,double salary)
    {
        this.id=id;
        this.name=name;
        this.salary=salary;
    }
    public void displayEmployee()
    {
        System.out.println("Employee id :"+id);
        System.out.println("Employee name :"+name);
        System.out.println("Employee salary :"+salary);
    }
}
