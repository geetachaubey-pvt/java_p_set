package com.company;
class Employees {
    int salary;
    String name;

    public int getSalary() {
        return salary;
    }

    public String getName(){
        return name;
    }
    public void setName(String n){
        name = n;
    }
}
public class cwh_39_Oops_ps {
    public static void main(String[] args) {
        // Problem 1
        Employees harry = new Employees();
        harry.setName("CodeWithHarry");
        harry.salary= 2000;
        System.out.println(harry.getSalary());
        System.out.println(harry.getName());
    }
}
