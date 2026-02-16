package com.prowings.synchronization;

public class TestVolatile {
	
	public static void main(String[] args) throws InterruptedException {
		
		System.out.println("main thread started!!");
		VolatileDemoTask task = new VolatileDemoTask();
		
		Thread t1 = new Thread(task);
		
		t1.start();
		
		Thread.sleep(2000);
		
		task.stop();
		
		System.out.println("main thread ended!!");
		
	}

}
