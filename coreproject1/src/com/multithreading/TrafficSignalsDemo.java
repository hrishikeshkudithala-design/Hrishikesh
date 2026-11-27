package com.multithreading;

class TrafficSignals extends Thread {
	@Override
	public void run() {
		try {
			System.out.println("Red Signal 🔴");
			Thread.sleep(5000);
			System.out.println("Yellow Signal 🔴");
			Thread.sleep(2000);
			System.out.println("Green Signal 🔴");
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			System.out.println(e);
		}
	}
}

public class TrafficSignalsDemo {
	public static void main(String[] args) {
	TrafficSignals t = new TrafficSignals();
	t.start();
	}
}