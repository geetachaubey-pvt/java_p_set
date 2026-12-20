package com.company;

class MyEmployee{
    private int id;
    private String name;

    public String getNmae(){
        return name;
    }

    public void setName(String n){
        name = n;
    }
    public void setId(int i){
        this.id = i;
    }
    public int getId(){
        return id;
    }

}
public class cwh_40_ch9_Acess_modifires_getters_setters {
    // Access Modifiers
    //Specifier where a property/methord is accessible There are four types of modifiers in java.
    // 1. Private
    // 2. Default
    // 3. Protected
    // 4. Public

    public static void main(String[] args) {
        MyEmployee harry = new MyEmployee();
//        harry.id = 25;
//        harry.name = "codeWithHarry"; -->Throws an error due to private access modifier
        harry.setName("codeWithHarry");
        System.out.println(harry.getNmae());
        harry.setId(334);
        System.out.println(harry.getId());
    }

    // Qick Quiz : Use these getter and setter from the main method
}
