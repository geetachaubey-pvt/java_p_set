package com.company;

class A{
    public int a;
    public int harry(){
        return 4;
    }
    public void math2(){
        System.out.println("I am methods 2 of class A");

    }
}
class B extends A{
    @Override
    public void math2(){
        System.out.println("I am methods 2 of class B");
    }

    public void math3(){
        System.out.println("I am methods 3 of class B");
    }
}
public class cwh_48_method_overriding {
    public static void main(String[] args) {
        A a = new A();           //object
        a.math2();

        B b = new B();
        b.math2();

    }
}
