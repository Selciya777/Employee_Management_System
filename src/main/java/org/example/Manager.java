package org.example;

public class Manager extends Employee {
    private final String department;
    public Manager(int id,String name,double salary,String department)
    {
        super(id,name,salary);
        this.department=department;
    }
    public void displayManager()
    {
        displayEmployee();
        System.out.println("Department :"+department);
    }
}
