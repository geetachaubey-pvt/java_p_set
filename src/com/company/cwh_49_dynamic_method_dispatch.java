package com.company;
class Phone{
    public void showTime(){
        System.out.println("Good Morning");
    }
    public void on(){
        System.out.println("My name is Java");
    }
}
class SmartPhone extends Phone{
    public void swagat(){
        System.out.println("Apka swagat hai");
    }
    public void name(){
        System.out.println("My name is Java in Class two");
    }
}
public class cwh_49_dynamic_method_dispatch {
    public static void main(String[] args) {
//        Phone obj = new Phone();                     // Allowd
//        SmartPhone smobj = new SmartPhone();         // Allowed
//        obj.name();


        Phone obj = new SmartPhone();     // yes  Allowed
        //SmartPhone obj2 = new Phone(); //Not Allowed

//        obj.greet();
//        obj.name();
//        obj.on();

        obj.showTime();
        obj.on();
        // obj.music();   Not Allowed
    }

}
