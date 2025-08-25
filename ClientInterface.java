package movieticketbooking;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ClientInterface {

	public static void main(String[] args) {

		User user1 = new User(1, "Ganesh", "ganesh@gmail.com");
		User user2 = new User(2, "chris", "cr7@gmail.com");

		Seat seat1 = new Seat(1, 15);
		Seat seat2 = new Seat(7, 15);
		Seat seat3 = new Seat(8, 16);
		Seat seat4 = new Seat(10, 16);

		Show show = new Show(1, new ArrayList<Seat>(Arrays.asList(seat1, seat2, seat3, seat4)),
				LocalDateTime.of(2025, 8, 25, 15, 20), 60, "SuFromSo");

		BookTicket bookTicket = new BookTicket(new SeatLockProvider(3600));

		ExecutorService ex = Executors.newFixedThreadPool(2);
		ex.submit(() -> {

			try {

				Booking booking = bookTicket.bookTicket(List.of(seat1, seat2), show, user1);
				Thread.sleep(1000);
				bookTicket.confirmBooking(booking, "UPI");
	            System.out.println("User 1 successfully booked seats " + booking.getSeats());

			} catch (Exception e) {
				System.out.println(user1.getName() + " failed to book ticket");
			}
		});

		ex.submit(() -> {

			try {

				Booking booking = bookTicket.bookTicket(List.of(seat2, seat3), show, user2);
				Thread.sleep(1000);
				bookTicket.confirmBooking(booking, "UPI");
				System.out.println("User 2 successfully booked seats " + booking.getSeats().toString());
				
			} catch (Exception e) {
				System.out.println(user2.getName() + " failed to book ticket");
			}
		});
		
		ex.shutdown();
	}
}
