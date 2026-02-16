package com.prowings.synchronization;

public class VolatileDemoTask implements Runnable{

	
	private  boolean flag = true;
	
	@Override
	public void run() {
		System.out.println("Run method started with flag : "+flag);
		while(flag) {
            // do something
			System.out.println("inside while loop!!!");
        }
        System.out.println("Loop Stopped!!");
	}

    public void stop() {
        flag = false;
    }
}
