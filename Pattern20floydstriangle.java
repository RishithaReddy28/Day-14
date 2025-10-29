package com.fundamentals.codegnan.patterns;

public class Pattern20floydstriangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5; // number of rows
        char ch = 'A'; // starting letter

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(ch);
                ch++; // move to next letter
            }
            System.out.println(); // move to next line
        }

	}

}
