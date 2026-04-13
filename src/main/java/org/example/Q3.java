package org.example;

import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        int[] table = new int[10];

        System.out.print("Enter number: ");
        n = sc.nextInt();

        for (int i = 0; i < 10; i++) {
            table[i] = n * (i + 1);
        }

        for (int i = 0; i < 10; i++) {
            System.out.println(n + " x " + (i + 1) + " = " + table[i]);
        }
    }
}