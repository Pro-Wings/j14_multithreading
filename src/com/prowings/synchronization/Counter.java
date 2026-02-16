package com.prowings.synchronization;

import java.util.concurrent.atomic.AtomicInteger;

public class Counter {
	
	AtomicInteger count = new AtomicInteger(0);
	
	public void increement()
	{
		count.incrementAndGet();
//		count++;
	}

}
