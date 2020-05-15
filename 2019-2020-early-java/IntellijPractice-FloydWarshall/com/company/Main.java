package com.company;

import java.util.Scanner;
import java.util.regex.*;

public class Main {

    private int num;
    static int sum;

    public Main() {
        num = 0;
    }

    public Main(int num) {
        this.num = num;
        sum += num;
    }

    public static void main( String[] args ) {
        Scanner scan = new Scanner(System.in);
        Main m = new Main(2);
        m.switchMethod();
        
    }

    public void switchMethod() {
        switch(num) {
            case 1: System.out.println("You've inputted 1");
            case 3: System.out.println("Proof of number 1");
                    break;
            case 2: System.out.println("2");
            default: System.out.println("You have inputted another number");
        }
    }

    public void tryCatchMethod(int n) {
        try {
            if ( n < 0 ) {
                throw new IllegalArgumentException();
            }
        }
        catch (IllegalArgumentException e) {
            System.out.println("Illegal Argument");
        }
    }

    public String binaryMethod(int n, int b) {
        String nums = "";
        //&
        nums += n & b;
        nums += "\n";
        //|
        nums += n | b;
        nums += "\n";
        //<<
        nums += n << b;
        nums += "\n";
        //>>
        nums += n >> b;
        nums += "\n";
        //>>>
        nums += n >>> b;
        nums += "\n";

        return nums;

    }

    public String ternaryMethod(int num1, int num2) {
        return num1 > num2 ? "Num1 is greater than num2" : "Num1 is greater than or equal to Num2";
    }

    public boolean regexMethod(String word) {
        Pattern p = Pattern.compile("a*b");
        Matcher m = p.matcher("aaaaab");
        return m.matches();
    }

    public int assertMethod(int num) {
        return 0;
    }

    public int forEachMethod() {
        return 0;
    }

    public int assertMethod1(int num) {
        return 0;
    }

    enum PractEnum {

        ONE(1),
        SEC(2),
        THIRD(3);

        private int num;

        PractEnum(int num) {
            this.num = num;
        }

        public int getPract() {
            return this.num;
        }

    }

    public void lambdaMethod() {

    }
    
}
