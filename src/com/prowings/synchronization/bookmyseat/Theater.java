package com.prowings.synchronization.bookmyseat;

public class Theater {
	
	int totalAvailableSeats = 10;
	
	public synchronized void bookSeat(int requestedSeats)
	{
		System.out.println("Booking requested by User : "+Thread.currentThread().getName());
		
		if(requestedSeats <= totalAvailableSeats)
		{
			System.out.println("Booking - "+requestedSeats +" Seats for User : "+Thread.currentThread().getName());
			totalAvailableSeats = totalAvailableSeats - requestedSeats;
			System.out.println("Booked "+requestedSeats +" for "+Thread.currentThread().getName() +" successfully!!");
		}
		else
		{
			System.out.println(requestedSeats + " seats not available... only remaining "+totalAvailableSeats+ " seats");
		}
		
		System.out.println("TOTAL REMAINING SEATS : "+totalAvailableSeats);
	}

}
