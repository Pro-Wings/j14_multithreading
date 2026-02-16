package com.prowings.synchronization.bookmyseat;

public class Theater {
	
	static int totalAvailableSeats = 10;
	
	public static synchronized void bookSeat(int requestedSeats)
	{
		
		System.out.println("Hiiii this is Thread - "+Thread.currentThread().getName());
		System.out.println("Hiiii this is Thread - "+Thread.currentThread().getName());
		System.out.println("Hiiii this is Thread - "+Thread.currentThread().getName());
		System.out.println("Hiiii this is Thread - "+Thread.currentThread().getName());
		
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
		
		System.out.println("Hello this is Thread - "+Thread.currentThread().getName());
		System.out.println("Hello this is Thread - "+Thread.currentThread().getName());
		System.out.println("Hello this is Thread - "+Thread.currentThread().getName());
		System.out.println("Hiiii this is Thread - "+Thread.currentThread().getName());

	}

}
