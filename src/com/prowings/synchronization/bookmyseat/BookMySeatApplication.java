package com.prowings.synchronization.bookmyseat;

public class BookMySeatApplication {
	
	public static void main(String[] args) throws InterruptedException {
		
		System.out.println("--------------BOOKING APPLICATION STARTED--------------------");
		Theater theater = new Theater();
		BookSeatsTask task1 = new BookSeatsTask(theater, 5);
		BookSeatsTask task2 = new BookSeatsTask(theater, 7);
		
		Thread t1 = new Thread(task1, "RAM-THREAD");
		Thread t2 = new Thread(task2, "SHAM-THREAD");
		
		t1.start();
		t2.start();
		
		t1.join();
		t2.join();
		
		System.out.println("_____SEAT BOOKING COMPLETED_____");
	}

}
