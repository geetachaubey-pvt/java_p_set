package com.company;

//any real world Object = properties + Behaviour
//       Object in Oops = Attributes + methods

class Employee{
    int id;
    String name;
    public void printdetails(){
        System.out.println("My id is" + id);
        System.out.println("and my name is" + name);
    }

}

public class cwh_38_custom_class {
    public static void main(String[] args) {
        System.out.println("this is custom class");
        Employee harry = new Employee();      //Instantiating a new Employee Object
        //Setting Attributes
        harry.id = 12;
        harry.name = "codewithHarry";

        //printing the Attributes
        System.out.println(harry.id);
        System.out.println(harry.name);
    }
}
