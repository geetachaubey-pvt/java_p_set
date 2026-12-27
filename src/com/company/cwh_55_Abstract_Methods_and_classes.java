package com.company;

interface Bicycle{
    final int a =45;
    void applyBrake(int decrement);
    void speedUp(int increment);
}
interface HornBicycle{
    int x=45;
   void bloHornk3g();
   void blogHornmhn();
}


class AvonCycle implements Bicycle ,HornBicycle{
  //  public int x =5;
    void blowHorn(){
        System.out.println("pee pee poo poo");
    }
    public void applyBrake(int decrement){
        System.out.println("Applying Brake");
    }
    public void speedUp(int increment){
        System.out.println("Applying Speedup");
    }
    public void  bloHornk3g() {
        System.out.println("sign a song");
    }
    public void blogHornmhn(){
        System.out.println("main hoon naa poo poo ");
    };
}

public class cwh_55_Abstract_Methods_and_classes {
    public static void main(String[] args) {
        //Abstract

        AvonCycle cycleHarry = new AvonCycle();
        cycleHarry.applyBrake(1);

        // you can create properties in Interface
        System.out.println(cycleHarry.a);
        System.out.println(cycleHarry.x);

        // You cannot modify the properties in Interfaces as they are final
       // cycleHarry.a = 452;
        System.out.println(cycleHarry.a);

        cycleHarry.bloHornk3g();
        cycleHarry.blogHornmhn();
    }
}
