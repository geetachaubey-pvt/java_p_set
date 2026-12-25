package com.company;

abstract class Parent2{
    public Parent2(){
        System.out.println("mai Base2 ka constructor huu");
    }
    public void sayHello(){
        System.out.println("Hello");
    }
    abstract public void greet1();
    abstract public void greet2();

}

class Child2 extends Parent2{
    @Override
    public void greet1(){
        System.out.println("Good Morning");
    }
    @Override
    public void greet2(){
        System.out.println("Good Morning");
    }
}

abstract class Child3 extends Parent2{
    public void th(){
        System.out.println(" I am good");
    }
}
public class cwh_53_Abstract_Class_and_methods {
    public static void main(String[] args) {
// Abstract -> Exixting in thought or as an idea without concrete existance

//        Abstract method  -> is declered without an implementation
//                         -> Abstract void moveTo(double deltaX, double deltaY

//        Abstract Class



//        Parent2 p = new Parent2(); // ye nhi kar sakta
        Child2 c = new Child2();
        Child2 d = new Child2();     // ye nhi kar sakti kuiki ye abstract class hai

    }
}
