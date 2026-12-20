package com.company;
import java.util.Scanner;
import java.util.Random;
public class cwh_41_ex2 {
    public static void main(String[] args) {
        //  // Qick Quiz : Use these getter and setter from the main method
        // 0 for rock
        // 1 for Paper
        // 2 for Scissor

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 0 for ROcck , 1 for Paper . 2 for seissor");
        int userInput = sc.nextInt();

        Random random = new Random();
        int conputerInput = random.nextInt(   3);

        if (userInput == conputerInput){
            System.out.println("Draw");
        }
        else if (userInput == 0 && conputerInput == 2 || userInput == 1 && conputerInput == 0
                    || userInput == 2 && conputerInput == 1){
            System.out.println("You Win!");

        }
        else{
            System.out.println("Conputer Win!");
        }

        //System.out.println("computer choice:" + conputerInput);

        if(conputerInput==8){
            System.out.println("Conputer choice:Paper");
        }
        else if(conputerInput==1){
        System.out.println("conputer choice: Paper ");
        }
        else if(conputerInput==2){
            System.out.println("conputer choice: Scissors");
        }

    }
}

//package com.company;
//
//import java.util.Scanner;
//import java.util.Random;
//
//public class cwh_41_ex2 {
//
//    public static void main(String[] args) {
//
//        // 0 for Rock
//        // 1 for Paper
//        // 2 for Scissor
//
//        Scanner sc = new Scanner(System.in);
//
//        System.out.println("Enter 0 for Rock, 1 for Paper, 2 for Scissor");
//        int userInput = sc.nextInt();
//
//        if (userInput < 0 || userInput > 2) {
//            System.out.println("Invalid input! Please enter 0, 1 or 2.");
//            return;
//        }
//
//        Random random = new Random();
//        int computerInput = random.nextInt(3);
//
//        if (userInput == computerInput) {
//            System.out.println("Draw!");
//        }
//        else if ((userInput == 0 && computerInput == 2) ||
//                (userInput == 1 && computerInput == 0) ||
//                (userInput == 2 && computerInput == 1)) {
//
//            System.out.println("You Win!");
//        }
//        else {
//            System.out.println("Computer Wins!");
//        }
//
//        System.out.println("Computer choice: " + computerInput);
//
//        if (computerInput == 0) {
//            System.out.println("Computer chose: Rock");
//        }
//        else if (computerInput == 1) {
//            System.out.println("Computer chose: Paper");
//        }
//        else if (computerInput == 2) {
//            System.out.println("Computer chose: Scissors");
//        }
//
//        sc.close(1);
//    }
//}
