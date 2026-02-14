package j14_multithreadingcom.prowings.threadcreation;

public class MyThread extends Thread{

	@Override
	public void run() {
		
		System.out.println("MyThread started!!!"+Thread.currentThread().getName());
		System.out.println("MyThread - executing some tasks!!!"+Thread.currentThread().getName());
		System.out.println("MyThread ended!!!"+Thread.currentThread().getName());
	}
	
	

}
