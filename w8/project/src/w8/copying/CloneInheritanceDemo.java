package w8.copying;

public class CloneInheritanceDemo {
    public static void main(String[] args) {
        Manager boss = new Manager("Ala", 9000);
        boss.addToTeam(new Employee("Ola", 5000));

        Employee e = boss;                       // static type: Employee
        Employee cloned = e.clone();             // dynamic binding: Manager.clone()
        Employee constructed = new Employee(e);  // always an Employee

        System.out.println(cloned);              // Manager[Ala, 9000.0] team=1
        System.out.println(constructed);         // Employee[Ala, 9000.0]

        boss.addToTeam(new Employee("Ela", 4000));
        boss.raise(10);
        System.out.println(boss);                // Manager[Ala, 9900.0] team=2
        System.out.println(cloned);              // Manager[Ala, 9000.0] team=1
    }
}
