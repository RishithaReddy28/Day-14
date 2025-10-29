package com.fundamentals.codegnan.patterns;

public class Pattern22pyramidhollow {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 5; // height of the pyramid

        for (int i = 1; i <= n; i++) {
            // Print leading spaces
            for (int j = i; j < n; j++) {
                System.out.print("  ");
            }

            // Print stars and spaces
            for (int j = 1; j <= (2 * i - 1); j++) {
                if (j == 1 || j == (2 * i - 1) || i == n) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }

            // Move to next line
            System.out.println();
        }

	}

}
