package com.multithreading;

class Counter{
	int count = 0;
	synchronized void increment() {
		count++;
	}
}


class TestMyThread implements Runnable{
	Counter c;
	TestMyThread(Counter c){
		this.c=c;
	}
	@Override
	public void run() {
		for(int i=1;i<=1000;i++) {
			c.increment();
		}
	}
}
public class SharedCounter {
	public static void main(String[] args) {
		Counter c = new Counter();
		TestMyThread t = new TestMyThread(c);
		Thread t1=new Thread(t);
		Thread t2 = new Thread(t);
		t1.start();
		t2.start();
		
		try {
			t1.join();
			t2.join();
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		System.out.println("Final Count: "+c.count);
	}
}