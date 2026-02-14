package j14_multithreadingcom.prowings.threadcreation;

public class ThreadCreationUsingRunnable {
	
	public static void main(String[] args) {
		
		System.out.println("inside main Thread!!!");
		MyThread2 thread1 = new MyThread2();
		Thread t1 = new Thread(thread1, "MyThread-One"); //---NEW state
		t1.setDaemon(true);
		t1.start(); //--- RUNNABLE -ReadytoRun or Running
		
		System.out.println("T1 Thread ID "+t1.getId());
		
		System.out.println("IS_DEAMON : "+t1.isDaemon());
		System.out.println(t1.getName());
		System.out.println("Current Thread state of T1: "+t1.getState());

		System.out.println("ACTIVE THREADS : "+Thread.activeCount());
		System.out.println("Current Thread : "+Thread.currentThread().getName());
		System.out.println("Current Thread state : "+Thread.currentThread().getState());

		Thread.currentThread().setPriority(10);
		System.out.println("THREAD PRIORITY : "+Thread.currentThread().getPriority());
	}

}
