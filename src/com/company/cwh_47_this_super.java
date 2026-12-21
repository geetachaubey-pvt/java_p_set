package com.company;

class EkClass{
    int a;
    public int getA() {
        return a;
    }

    EkClass(int v){
        this.a = v;
    }
    //this keyword
    //this is a way for us to reference an object of the class which is being created/referenced.

    public int returnone(){
        return 1;
    }
}
class DoClass extends EkClass{
    DoClass(int c){
        super(c);   //super -> A reference variable used to refer immediate parent class object
        System.out.println("I am constructor ");
    }
}
public class cwh_47_this_super {
    public static void main(String[] args) {
        EkClass e = new EkClass(65);
        DoClass d = new DoClass(5);
        System.out.println(e.getA());
    }

}
