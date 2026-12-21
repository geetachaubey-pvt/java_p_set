package com.company;

class Base1{
    Base1(){
        System.out.println("i am constructor");
    }
    Base1(int x){
        System.out.println("I am an overloaded constructor with value of a as:" + x);
    }

//    public int getX() {
//        return x;
//    }
//
//    public void setX(int x) {
//        this.x = x;
//    }
//
//    public int x;
}

class Derived1 extends Base1{
    Derived1(){
//        super(0);
        System.out.println("I am derived class constructer");
    }
    Derived1(int x,int y){
        super(2);
        System.out.println("I am an overloaded constructor od Derived with value of x as:" + y);
    }


//    public int getY() {
//        return y;
//    }
//
//    public void setY(int y) {
//        this.y = y;
//    }
//
//    public int y;
}
class ChildOfdDerived extends Derived1{
    ChildOfdDerived(){
        System.out.println("I am a child of derived constructor");
    }
    ChildOfdDerived(int x, int y, int z){
        super(x , y);
        System.out.println("I am a child of derived constructor of Derived with value of Z as:" + z);
    }

}
public class cwh_46_construction_in_inheritence {
    public static void main(String[] args) {
        //Base1 b= new Base1();
        //Derived1 d = new Derived1();
       // Derived1 d = new Derived1( 14,9);
        ChildOfdDerived cd = new ChildOfdDerived( 12,13,15);


    }
}
