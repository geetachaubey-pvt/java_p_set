package com.company;

public class cwh_26_arrays {
    public static void main(String[] args) {
        /*
         ARRAY -> collection of similiar type of data
         class of 500 students  - you have to store 500 student marks
        You have 2  options:
        1. create 500 variables
        2. Use Arrays (recommended)
         */
        //there are three main ways to create an array in java
        //1. declaration and memory allocation
        //   int [] marks = new int[5];

        //2. declaration and then memory allocation
//         int[] marks ;
//        marks = new int[5];
//        //initialization
//        marks[0] = 100;
//        marks[1] = 60;
//        marks[2] = 78 ;
//        marks[3] = 98;
//        marks[4] = 86;
//        // marks[5] = 96; -----throws an error
//        System.out.println(marks[4]);

        //3. Declartion, memory allocation and initialization together
        int [] marks = {98,45,79,99,80};
        System.out.println(marks[4]);
        /*
        int []
         */
    }
}
