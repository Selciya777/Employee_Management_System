package org.example;
import java.util.*;
public class Main
{
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Choose Employee Type");
        System.out.println("1.Manager");
        System.out.println("2.Developer");
        int choice=sc.nextInt();sc.nextLine();
        System.out.println("Enter Employee id: ");
        int id=sc.nextInt();sc.nextLine();
        System.out.println("Enter Employee Name: ");
        String name=sc.nextLine();
        System.out.println("Enter the salary :");
        double salary=sc.nextDouble();sc.nextLine();
        if(choice==1)
        {
            System.out.println("Enter the department :");
            String department=sc.nextLine();
            Manager manager=new Manager(id,name,salary,department);
            System.out.println("Manager Details");
            manager.displayManager();
        }
        else if(choice==2)
        {
            System.out.println("Enter the language :");
            String lang=sc.nextLine();
            Developer developer=new Developer(id,name,salary,lang);
            System.out.println("Developer Details");
            developer.displayDeveloper();
        }
        else {
            System.out.println("Invalid Choice");
        }
        sc.close();
    }
}