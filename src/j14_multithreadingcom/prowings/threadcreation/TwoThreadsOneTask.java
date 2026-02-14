package j14_multithreadingcom.prowings.threadcreation;

import java.util.Arrays;

public class TwoThreadsOneTask {

	public static void main(String[] args) throws InterruptedException {
		
		int[] numbers = new int[200];

        // initialize array
        for (int i = 0; i < 200; i++) {
            numbers[i] = i + 1;
        }
		
        ArrayElementMultiplyTask multiplyTask1 = new ArrayElementMultiplyTask(numbers, 0, 100);
        ArrayElementMultiplyTask multiplyTask2 = new ArrayElementMultiplyTask(numbers, 101, 200);
        
        Thread t1 = new Thread(multiplyTask1, "Thread-T1");
        Thread t2 = new Thread(multiplyTask2, "Thread-T2");
        
        t1.start();
        t2.start();
        
        // Wait for both to finish
        t1.join();
        t2.join();

        System.out.println("All elements multiplied successfully.");
        
        
	}
	
}
