package com.company;

class Circle{
    public int radius;
    Circle(int r){
        System.out.println("I am circle parameterized constructor");
        this.radius = r;
    }

    public double are(){
        return Math.PI*this.radius*this.radius;
    }
}

class Cylinder1 extends Circle{
    public int height;
    Cylinder1(int r ,int h){
        super(r);
        System.out.println("I am cylinder1 parameterized constructer");
        this.height = h;
    }

    public double vloume(){
        return Math.PI*this.radius*this.radius*this.height;
    }
}
public class cwh_52_ch10_inheritance_ps {
    public static void main(String[] args) {
        // Problem1: create a class circle and use inheritance to create another class cylinder from it.

        // Cylinder1 obj = new Cylinder1(12 , 4);
        //Circle objC =new Circle(12);

        //Problem 2: Create a class rectangle and use inheritance to create another class cuboid.
        // Try to keep it as class to real world scenorio ans possible.

        //create methods for area & Volume in problem2 getter & setter
    }
}
