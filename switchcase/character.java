package com.switchcase;

public class character {
	public static void main(String[] args) {
		char letter ='a';
		switch (letter) {
		case 'A','B','C', 'D','E','F','G','H','I','J',
        'K','L', 'M', 'N','O',
        'P','Q', 'R', 'S','T',
        'U','V','W', 'X', 'Y','z':
        	System.out.println("uppercase");
		    break;
		default:
			System.out.println("lowercase");		
	}

}
}