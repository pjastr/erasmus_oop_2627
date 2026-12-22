package w8.copying;

import java.util.ArrayList;
import java.util.List;

public class Manager extends Employee {
    private List<Employee> team = new ArrayList<>();   // cannot be final:
                                                       // clone() reassigns it
    public Manager(String name, double salary) {
        super(name, salary);
    }

    public void addToTeam(Employee e) {
        team.add(e);
    }

    public int teamSize() {
        return team.size();
    }

    @Override
    public Manager clone() {                     // covariant return type
        Manager copy = (Manager) super.clone();  // Employee.clone(): a Manager
        copy.team = new ArrayList<>(team);       // own list, the same employees
        return copy;
    }
    // with "private final List<Employee> team":
    // copy.team = ...   error: cannot assign a value to final variable team

    @Override
    public String toString() {
        return super.toString() + " team=" + team.size();
    }
}
