package j14_multithreadingcom.prowings.threadcreation;

public class ThreadCreationDemo {
	
	public static void main(String[] args) {
		
		System.out.println("main thread started!!");
		MyThread t1 = new MyThread();
		
//		t1.run(); //It will execute as a normal method in main thread only - i.e. JVM won't create a new Thread here
		
		t1.start();
//
//		MyThread t2 = new MyThread();
//		t2.start();
		
//		MyThread2 mt = new MyThread2();
//		
//		Thread t3 = new Thread(mt);
//		t3.run();
//		t3.start();
		
		System.out.println("main thread ended!!");
	}

}
