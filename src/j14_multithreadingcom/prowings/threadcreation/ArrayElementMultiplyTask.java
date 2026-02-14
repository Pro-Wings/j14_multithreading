package j14_multithreadingcom.prowings.threadcreation;

import java.util.Arrays;

public class ArrayElementMultiplyTask implements Runnable{

    private int[] array;
    private int start;
    private int end;
    
	public ArrayElementMultiplyTask(int[] array, int start, int end) {
		super();
		this.array = array;
		this.start = start;
		this.end = end;
	}



	@Override
	public void run() {
		
		System.out.println("Before Multiplication : "+Arrays.toString(array));
		for (int i = start; i < end; i++) {
            array[i] = array[i] * 2;
        }
        System.out.println(Thread.currentThread().getName() + " completed from index " + start + " to " + (end));
        
        System.out.println("After Multiplication : "+Arrays.toString(array));
		
	}

}
