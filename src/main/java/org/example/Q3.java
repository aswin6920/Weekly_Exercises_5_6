package org.example;

import java.util.Scanner;
public class Q3 {
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        int number, digit;
        int[] digits = new int[10];
        System.out.print("Enter a number :");
        number = in.nextInt();
        while(number > 0)
        {
            digit = number % 10;
            digits[digit]++;
            number /= 10;
        }
        for(int i = 0; i < 10; i++)
        {
            System.out.println("Frequency of " + i + " = " + digits[i]);
        }
        in.close();
    }
}