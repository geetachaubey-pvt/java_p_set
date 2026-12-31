package com.company;
interface MyCamera2 {
    void takeSnap();
    void recordVideo();
    private void greet() {
        System.out.println("Good Morning");
    }
    default void record4kVideo() {
        greet();
        System.out.println("Recording in 4K");
    }
}

interface MyWifi2 {
    String[] getNetworks();
    void connectToNetworks(String network);
}

class MyCellPhone2 {
    void callNumber(int phoneNumber) {
        System.out.println("Calling " + phoneNumber);
    }
    void pickCall() {
        System.out.println("Connecting...");
    }
}

class MySmartPhone2 extends MyCellPhone2
        implements MyWifi2, MyCamera2 {

    @Override
    public void takeSnap() {
        System.out.println("Taking snap");
    }

    @Override
    public void recordVideo() {
        System.out.println("Recording video");
    }

    @Override
    public void record4kVideo() {
        System.out.println("Taking snap and recording in 4K");
    }

    @Override
    public String[] getNetworks() {
        System.out.println("Getting list of networks");

        String[] networksList = {
                "Harry", "Prashanth", "Anjali5G"
        };

        return networksList;
    }

    @Override
    public void connectToNetworks(String network) {
        System.out.println("Connecting to " + network);
    }

    public void sampleMeth() {
        System.out.println("Method called");
    }
}

public class cwh_59_polymorphism_in_Interfaces {

    public static void main(String[] args) {

        // Using smartphone as a camera
        MyCamera2 cam1 = new MySmartPhone2();
//        cam1.getNetworks(); --> Not allowed
        cam1.takeSnap();
        cam1.recordVideo();
        cam1.record4kVideo();

        // Using Mysmartphone as a Mysmartphone
        MySmartPhone2 s = new MySmartPhone2();

        s.sampleMeth();
        s.recordVideo();
        s.getNetworks();
        s.callNumber(987654321);
        s.pickCall();

        // Using WiFi methods
        String[] networks = s.getNetworks();

        for (String network : networks) {
            System.out.println(network);
        }

        s.connectToNetworks("Anjali5G");
    }
}
