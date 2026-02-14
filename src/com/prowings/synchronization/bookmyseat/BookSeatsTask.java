package com.prowings.synchronization.bookmyseat;

public class BookSeatsTask implements Runnable{

	Theater theater;
	int requestedSeats;
	
	public BookSeatsTask(Theater theater, int requestedSeats) {
		super();
		this.theater = theater;
		this.requestedSeats = requestedSeats;
	}

	@Override
	public void run() {
		
		theater.bookSeat(requestedSeats);
		
	}
	
	

}
