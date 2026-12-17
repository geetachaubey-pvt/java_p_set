package com.company;

public class cwh_31_java_mathods {

    static void tellJoke(){
        System.out.println("I invented a new word\n" +
                "Plagiarism");
    }
    static int logic (int x, int y){
        int z;
        if(x>y){
            z = x+y;
        }
        else{
            z = (x+y)*5;
        }
        x = 566;
        return z;
    }

    public static void main(String[] args) {
        int a = 5;
        int b = 7;
        int c;
        c = logic(a,b);
//        Method invocation using object ceration
//        cwh_31_java_methods obj = new cwh_31_methods();
//        c1 = obj.logic(a , b);
        System.out.println(a +" "+b);



//        if(a>b){
//            c = a+b;
//        }
//        else{
//            c = (a+b)*5;
//        }
        int a1 = 5;
        int b1 = 7;
        int c1;
        //c1 = obj.logic(a1,b1);

//        if(a1>b1){
//            c1 = a1+b1;
//        }
//        else{
//            c1 = (a1+b1)*5;
//        }
        System.out.println(c);
//        System.out.println(c1);


    }
}
