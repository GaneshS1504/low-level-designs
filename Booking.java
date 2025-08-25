package movieticketbooking;

import java.util.List;

public class Booking {
	
	static enum Status{
		CREATED,
		BOOKED,
		FAILED
	}
	
	private String id;
	private Status status;
	private String paymentRef;
	private User userId;
	private List<Seat> seats;
	private Show showId;
	
	public Booking(String id, Status status, String paymentRef, User userId, List<Seat> seats, Show showId) {
		super();
		this.id = id;
		this.status = status;
		this.paymentRef = paymentRef;
		this.userId = userId;
		this.seats = seats;
		this.showId = showId;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status status) {
		this.status = status;
	}

	public String getPaymentRef() {
		return paymentRef;
	}

	public void setPaymentRef(String paymentRef) {
		this.paymentRef = paymentRef;
	}

	public User getUserId() {
		return userId;
	}

	public void setUserId(User userId) {
		this.userId = userId;
	}

	public List<Seat> getSeats() {
		return seats;
	}

	public void setSeats(List<Seat> seats) {
		this.seats = seats;
	}

	public Show getShowId() {
		return showId;
	}

	public void setShowId(Show showId) {
		this.showId = showId;
	}

	@Override
	public String toString() {
		return "BookingRrquest [id=" + id + ", status=" + status + ", paymentRef=" + paymentRef + ", userId=" + userId
				+ ", seats=" + seats + ", showId=" + showId + "]";
	}
	
	
}
