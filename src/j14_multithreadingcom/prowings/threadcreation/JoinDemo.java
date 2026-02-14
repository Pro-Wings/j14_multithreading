package j14_multithreadingcom.prowings.threadcreation;

public class JoinDemo {
	
	public static void main(String[] args) throws InterruptedException {
		
		Thread t1 = new Thread(() -> {
            System.out.println("Worker started");
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {}
            System.out.println("Worker finished");
        });

        t1.start();

        System.out.println("Main waiting for worker...");
        t1.join();   // main waits here

        System.out.println("Main continues after worker finishes");
		
	}

}
