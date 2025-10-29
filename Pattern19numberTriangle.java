package com.fundamentals.codegnan.patterns;

public class Pattern19numberTriangle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n = 6; // number of rows

        for (int i = 1; i <= n; i++) {
            // Print leading spaces
            for (int j = i; j < n; j++) {
                System.out.print(" ");
            }

            // Print the numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }

            // Move to the next line
            System.out.println();
        }
	}

}
