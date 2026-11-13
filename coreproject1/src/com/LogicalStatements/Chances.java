package com.LogicalStatements;

import java.util.Random;
import java.util.Scanner;

public class Chances {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Random random = new Random();
		int number = random.nextInt(10);
		for (int i = 1; i <= 3; i++) {
			System.out.println("Attempt " + i + "-Enter your guess: ");
			int guess = sc.nextInt();
			if (guess == number) {
				System.out.println("You Won!");
				break;
			}
			if (i == 3) {
				System.out.println("You Lost!");
				System.out.println("The random number was: " + number);
			} else {
				System.out.println("Wrong guess!Try again");
			}
		}
		sc.close();
	}
}