package com.multithreading;

class TestThread extends Thread{
	
	@Override
	public void run() {
		System.out.println("Run method started");
	}
}

public class TestThreadDemo {

	public static void main(String[] args) {
		TestThread t1 = new TestThread();
		t1.start();
		t1.start();
	}

}
