package com.va.week11.thread;

/*
 * This example will demos-- how to make your machine  go to sleep.. and pause the excecution 
 * using thread.
 * 
 */

public class MyThread extends Thread {

	public MyThread(String name) {
		super(name);
	}

	@Override
	public void run() {

		for (int i = 0; i < 5; i++)
			System.out.println(Thread.currentThread().getName() + "Is running Iteration " + i);
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			System.out.println("Exception occrured" + e.getMessage());

		}

	}

	public static void main(String[] args) {

		MyThread t1 = new MyThread("My first thread");
		MyThread t2 = new MyThread("My second thread");

		t1.start();
		t2.start();
		
		t1.getPriority();
		t2.getPriority();
		

	}
}
