package j14_multithreadingcom.prowings.threadcreation;

public class ManyThreadsSingleTask {
	
	
	public static void main(String[] args) {
		
		Thread t1 = new Thread(new MyThread2(), "MT-11");
		Thread t2 = new Thread(new MyThread2(), "MT-22");
		Thread t3 = new Thread(new MyThread2(), "MT-33");
		Thread t4 = new Thread(new MyThread2(), "MT-44");
		
		t1.start();
		t2.start();
		t3.start();
		t4.start();
		
	}

}
