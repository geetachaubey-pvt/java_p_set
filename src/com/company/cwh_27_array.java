package com.company;

import java.sql.SQLOutput;

public class cwh_27_array {
    public static void main(String[] args) {
//        int []marks = {98, 45, 79, 99,80};
//        float []marks = {98.2f, 45.3f, 79.5f, 99.6f,80.98f};
//        String [] student = {"Harry", "Rohan", "Subham" , "lovish" };
//        System.out.println(student.length);
        int []marks = {98, 45, 79, 99,80};
//        System.out.println(marks.length);

        // displaying the Array (Naive way)
        System.out.println(marks[0]);
        System.out.println(marks[1]);
        System.out.println(marks[2]);
        System.out.println(marks[3]);
        System.out.println(marks[4]);

        // displaying the Array (for loop)
        System.out.println("Printing using for loop");
        for(int i=0; i<marks.length;i++){
            System.out.println(marks[i]);

        }
        // Displaing the Array (for loop)
        System.out.println("Printing using for loop in reverse order");
        for(int i=marks.length-1;i>=0; i--){
            System.out.println(marks[i]);
        }

        // Quick Quiz: Displaying the Array (for-each loop)
        System.out.println("Printing using for-each loop ");
        for(int element:marks){
            System.out.println(element);
        }
    }
}
