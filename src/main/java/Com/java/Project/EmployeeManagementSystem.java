package Com.java.Project;

// 1. Empolyee(Base class - Encapsulation)

import java.util.Scanner;

class Employee {
     private int id ;
     private String name;
     private double salary;

     public Employee(int id, String name , double salary){
         this.id = id;
         this.name = name;
         this.salary = salary;

     }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }


    public void displayDetails(){
        System.out.println("Employee ID:" +id);
        System.out.println("Name:" +name);
        System.out.println("Salary:" +salary);
    }
}


// 2. Manager class (Inheritance + Polymorphism)

class Manager extends Employee {
    private double bonus;

    public Manager (int id, String name,double salary,double bonus){
        super(id, name, salary);
        this.bonus =bonus;
    }

    public void displayDetails(){
        super.displayDetails();
        System.out.println("Bonus: " +bonus);
        System.out.println("total Salary: " +( getSalary() + bonus));
    }
}


// 3. Developer (Inheritance)

class Developer extends Employee {
    private String language ;

    public Developer (int empid, String name, double salary, String language){
        super(empid, name, salary);
        this.language = language;
    }

    public void displayDetails(){
        super.displayDetails();

        System.out.println("Programming Language: " +language);
    }
}


// 4. Main class(user Input)


public class EmployeeManagementSystem {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);

        System.out.println("Choose Employee Type: ");
        System.out.println("1.Employee");
        System.out.println("2.Manager");
        System.out.println("3.Developer");

        int choice =sc.nextInt();
             sc.nextLine();

        System.out.println("Enter ID:");
        int id =sc.nextInt();
             sc.nextLine();

        System.out.println("Enter Name:");
        String name =sc.nextLine();


      System.out.println("Enter salary:");
       double salary =sc.nextDouble();

             Employee emp =null;

             if(choice==1){
                 emp=new Employee(id,name,salary );
             }
             else if (choice ==2){
                 System.out.println("Enter Bonus:");
                 double bonus =sc.nextDouble();
                 emp =new Manager(id,name,salary,bonus);
        }
             else if (choice ==3){
                 sc.nextLine();
                 System.out.println("Enter Programmimg Lanaguage:");
                 String language =sc.nextLine();
                 emp =new Developer(id,name,salary,language);
             }
             else {
                 System.out.println(" Invalid choice!");
                 return;
             }
        System.out.println("\n-----Employee Details -----");
             emp.displayDetails();

             sc.close();
    }
}






