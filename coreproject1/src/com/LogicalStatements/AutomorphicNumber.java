package com.LogicalStatements;

import java.util.Scanner;

public class AutomorphicNumber {

	public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number : ");
    int n = sc.nextInt();//25
    int square = n * n;//625
    int temp = n;
    int divisor = 1;
    for(;temp>0;temp=temp/10) {
    	 divisor = divisor * 10;
    }
    if(square % divisor == n) {
    	System.out.println("Automorphic number");
    }else {
    	System.out.println("not an automorphic number");
    }
    sc.close();
	}
}