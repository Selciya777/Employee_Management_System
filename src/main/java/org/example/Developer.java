package org.example;

public class Developer extends Employee {
    private final String language;
    public Developer(int id,String name,double salary,String language)
    {
        super(id,name,salary);
        this.language=language;
    }
    public void displayDeveloper()
    {
        displayEmployee();
        System.out.println("language :"+language);
    }
}
