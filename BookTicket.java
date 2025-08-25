package movieticketbooking;

import java.util.List;
import java.util.UUID;

public class BookTicket {

	private final ISeatLockProvider lockProvider;
	BookingRepository bookingRepository = new BookingRepository();

	public BookTicket(ISeatLockProvider lockProvider) {
		this.lockProvider = lockProvider;
	}

	public Booking bookTicket(List<Seat> seats, Show show, User user) throws Exception {
		
		Booking booking = null;
		
		try {
			lockProvider.lockSeat(show, seats, user);
			booking = new Booking(UUID.randomUUID().toString(), Booking.Status.CREATED, null, user, seats, show);

			bookingRepository.save(booking);
			System.out.println("Booking Created for " + user.getName() + " " +booking.getId());

		}catch (Exception e) {
			System.out.println(user.getName() + " failed to get seat lock");
		}
		
		return booking;

	}

	public void confirmBooking(Booking booking, String paymentType) throws InterruptedException {

		if (booking.getStatus() != Booking.Status.CREATED)
			throw new IllegalStateException("Booking is not in valid statefor confirmation");

		for (Seat seat : booking.getSeats()) {

			if (!lockProvider.validateLock(booking.getShowId(), seat, booking.getUserId())) {
				throw new RuntimeException("Seat " + seat.getSeatId() + " is not available");
			}
		}

		double amount = mockCharge(booking.getSeats());
		payAmount(paymentType, amount);

		lockProvider.unlockSeats(booking.getShowId(), booking.getSeats(), booking.getUserId());

		booking.setPaymentRef("pay-" + UUID.randomUUID().toString());
		booking.setStatus(Booking.Status.BOOKED);
		System.out.println("Bookng Confirmed: " + booking.getId());
	}

	private void payAmount(String paymentType, double amount) throws InterruptedException {

		if (paymentType.equals("UPI")) {
			Thread.sleep(2000);
		}
	}

	private double mockCharge(List<Seat> seats) {

		double gsRate = 0.13;
		int cost = 150;

		double subtotal = seats.size() * cost;
		double gst = subtotal * gsRate;
		return subtotal + gst;
	}
}
