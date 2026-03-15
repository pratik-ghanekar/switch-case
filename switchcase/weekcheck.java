package com.switchcase;

public class weekcheck {
	public static void main(String[] args) {
		int day =2;
		switch(day) {
		case 1,2,3,4,5:
			System.out.println("weeekday");
		    break;
		case 6,7:
			System.out.println("weekend");
		    break;
		default:
			System.out.println("enter proper no.");
		}
	}

}
