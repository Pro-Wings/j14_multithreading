package j14_multithreadingcom.prowings.threadcreation;

public class MyThread2 implements Runnable{

	@Override
	public void run() {
		
		System.out.println("inside MyThread2's run()!!!");
		System.out.println("******Current Thread : "+Thread.currentThread().getName());
		
	}

	
	

}
