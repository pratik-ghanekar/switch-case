package com.switchcase;

public class Shapes {
	public static void main(String[] args) {
		int choice = 1;

        switch(choice) {

            case 1:
                int side = 4;
                System.out.println("Area of Square = " + (side * side));
                break;

            case 2:
                int r = 3;
                System.out.println("Area of Circle = " + (3.14 * r * r));
                break;

            case 3:
                int l = 5;
                int b = 3;
                System.out.println("Area of Rectangle = " + (l * b));
                break;
        }
	}

}

