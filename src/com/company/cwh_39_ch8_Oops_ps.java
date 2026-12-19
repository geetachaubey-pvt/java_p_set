package com.company;
class Employees {
    int salary;
    String name;

    public int getSalary() {
        return salary;
    }

    public String getName(){
        return name;
    }
    public void setName(String n){
        name = n;
    }

}

class CellPhone{
    public void Ringing(){
        System.out.println("Ringing..");
    }
    public void vibrate(){
        System.out.println("vibraing..");
    }
    public void ring(){
        System.out.println("Ringing..");
    }
    public void callFriend(){
        System.out.println("Calling Geeta..");
    }

}
class Square{
    int side;
    public int area(){
        return side*side;
    }
    public int perimeter(){
        return 4*side;
    }
}
class Tommy{
    public void hit(){
        System.out.println("Hitting the enemy");
    }
    public void run(){
        System.out.println("runing the enemy");
    }
    public void fire(){
        System.out.println("firing the enemy");
    }
}

public class cwh_39_ch8_Oops_ps {
    public static void main(String[] args) {
        // Problem 1
        Employees harry = new Employees();
        harry.setName("CodeWithHarry");
        harry.salary= 2000;
        System.out.println(harry.getSalary());
        System.out.println(harry.getName());

        //Problem 2
        CellPhone asus = new CellPhone();
        asus.callFriend();
        asus.vibrate();
        asus.ring();

        //Problem 3
        Square sq = new Square();
        sq.side = 4;
        System.out.println(sq.area());
        System.out.println(sq.perimeter());

        // Problem 5
        Tommy player1 = new Tommy();
        player1.fire();
        player1.run();
        player1.hit();



    }
}
