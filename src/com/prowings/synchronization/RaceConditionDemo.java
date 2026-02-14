package com.prowings.synchronization;

public class RaceConditionDemo {
	
	public static void main(String[] args) throws InterruptedException {
		
		Counter counter = new Counter();
		
		CounterTask task = new CounterTask(counter);
		
		Thread t1 = new Thread(task, "THREAD-T1");
		Thread t2 = new Thread(task, "THREAD-T2");
		
		t1.start();
		t2.start();
		
		t1.join();
		t2.join();
		
		System.out.println("Final count : "+counter.count);
		
		
	}

}
