package com.company;

//Q1.Create an abstract class pen with methods Write() and refill() as abstract methods.
abstract class Pen{
    abstract void write();
    abstract void refill();
}
class FountainPen extends Pen{
    void write(){
        System.out.println("Write");
    }
    void refill(){
        System.out.println("Refill");
    }
    void changeNib(){
        System.out.println("changing the nib");
    }

}
//Q3.crete a class monkey with jump() and bite() methods. Create a class Human which inherites this monkey class and
//    implements basicAnimal inetrfaces with eat() and sleep methods.
class Monkey{
    void jump(){
        System.out.println("Jumping..");
    }
    void bite(){
        System.out.println("Biting...");
    }
}
interface  BasicAnimal{
    void eat();
    void sleep();
}
class Human extends Monkey implements BasicAnimal{
    void speak(){
        System.out.println("Hello sir");
    }

    @Override
    public void eat(){
        System.out.println("Eating");
    }
    @Override
    public void sleep(){
        System.out.println("sleeping");
    }

}

//Q5. Demonstrate polymorphism using monkey class from Q3.

public class cwh_60_ps_abstract_classes_and_interfaces {
    public static void main(String[] args) {
        //Q1 + Q2
        FountainPen pen = new FountainPen();
        pen.changeNib();
        // Q3
        Human harry = new Human();
        harry.sleep();

        //Q5
        Monkey m = new Human();
//        m.speak(); --> Not Allowed
//        cannot use speak method because the reference is monkey which does not have speak method

        BasicAnimal lovish = new Human();
//        lovish.speak(); --> error
        lovish.eat();
}}
//Q2.Use the class from Q1 to crete a concrete class fountainPen with additional method changeNib()