package com.company;

public class cwh_33_variable_Arguments {
    static int sum(int ...arr){
        //Available as int []arr
        int result =0;
        for(int a: arr){
            result += a;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("Welcome to ver_args tutorial");
        System.out.println("The sum of 4 and 5 is: " + sum());
                System.out.println("The sum of 4 and 5 is: " + sum( 4 , 6));
        System.out.println("the sum of 4, 3 and 5 is:" + sum( 4, 5, 6));
        System.out.println("the sum of 4, 3 and 5 is:" + sum( 4, 5, 6 , 5));

    }
}

//    static int sum(int a, int b){
//        return a+b;
//    }
//    static int sum(int a, int b , int c){
//        return a+b+c;
//    }
//    static int sum(int a, int b , int c, int d){
//        return a+b+c+d;
//    }

   // static int sum(int ...arr){
        //Available as int []arr
//        int [] arr;
//        int result =0;
//        for(int a: arr){
//            result += a;
//        }
//        return result;




