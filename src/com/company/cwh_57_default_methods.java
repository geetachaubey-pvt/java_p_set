package com.company;

interface MyCamera{
    void takeSnap();
    void recordVideo();
    private void greet(){
        System.out.println("Good Morning");
    }
    default void record4kVideo(){
        greet();
        System.out.println("Recordingin 4k");
    }

}

interface MyWifi{
    String[] getNetworks();
    void connectToNetworks(String network);
}

class MyCellPhone{
    void callNumber(int phoneNumber){
        System.out.println("Calling" + phoneNumber);
    }
    void pickCall(){
        System.out.println("Cannecting...");
    }
//
static class MySmartPhone extends MyCellPhone implements MyWifi, MyCamera{
    public void takeSnap(){
        System.out.println("Taking snap");
    }
    public void recordVideo(){
        System.out.println("Taking snap");
    }
    public void record4kVideo(){
        System.out.println("taking snap and recording in 4k");
    }
    public String[] getNetworks(){
        System.out.println("Getting List of Networks");
        String[] networksList = {"Harry", "Prashanth" ,"Anjali5G"};
        return networksList;
    }
    public void connectToNetworks(String network){
        System.out.println("Connecting to" + network);
    }
}
public class cwh_57_default_methods {
    public static void main(String[] args) {
        MySmartPhone ms = new MySmartPhone();
        ms.record4kVideo();
//        ms.greet();   -> Throws an error!
        String[] ar = ms.getNetworks();
        for(String item: ar){
            System.out.println(item);
        }
    }
}
}
