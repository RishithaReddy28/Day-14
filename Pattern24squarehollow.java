package com.fundamentals.codegnan.patterns;

public class Pattern24squarehollow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 6; // size of the square

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                // Print '*' for the border, otherwise space
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            // Move to the next line
            System.out.println();
        }

	}

}
