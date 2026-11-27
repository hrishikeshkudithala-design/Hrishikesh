package com.multithreading;

 class EvenThread extends Thread{
	 @Override
	public void run() {
		System.out.println("Even Numbers: ");
		for(int i=2;i<=20;i+=2) {
			System.out.println(i);
		}
	}
 }
  class OddThread extends Thread{
	  @Override
	public void run() {
		System.out.println("Odd Numbers: ");
		for(int i=1;i<=19;i+=2) {
			System.out.println(i);
		}
	}
  }

public class TestThreadDemo2 {
	public static void main(String[] args) {
		
		EvenThread t1 = new EvenThread();
		OddThread t2 = new OddThread();
		t1.start();
		t2.start();
	}
}