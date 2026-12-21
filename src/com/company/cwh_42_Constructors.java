package com.company;
class MyMainEmployee{
    private int id;
    private String name;

    /// Constructers in Java
    //  //A member function used to intialige an object while creating it.

//     public MyMainEmployee(){
//         id= 45;
//         name = "your-name-here";
//     }
    public MyMainEmployee(String myName, int Id){
         id= 45;
         name = "myName";
     }
     public MyMainEmployee(String myName){
        id = 1;
        name = myName;
     }

    public String getName() {return name;}
    public void setName(String n){this.name = n;}
    public void setId(int i){ this.id = i;}
    public int getId(){ return id;}
}
public class cwh_42_Constructors {
    public static void main(String[] args) {

        MyMainEmployee harry = new MyMainEmployee("ProgramingWithHarry" ,4);

//        harry.setName("CodeWithHarry");
//        harry.setId(34);
        System.out.println(harry.getId());
        System.out.println(harry.getName());

        System.out.println(harry.getId());


    }

}
