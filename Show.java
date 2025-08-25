package movieticketbooking;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;

public class Show {
	
	private int showId;
	private List<Seat> seats;
	private LocalDateTime time;
	private long duration;
	private String movie;
	
	public Show(int showId, List<Seat> seats, LocalDateTime time, long duration, String movie) {
		super();
		this.showId = showId;
		this.seats = seats;
		this.time = time;
		this.duration = duration;
		this.movie = movie;
	}

	public int getShowId() {
		return showId;
	}

	public void setShowId(int showId) {
		this.showId = showId;
	}

	public List<Seat> getSeats() {
		return seats;
	}

	public void setSeats(List<Seat> seats) {
		this.seats = seats;
	}

	public LocalDateTime getTime() {
		return time;
	}

	public void setTime(LocalDateTime time) {
		this.time = time;
	}

	public long getDuration() {
		return duration;
	}

	public void setDuration(long duration) {
		this.duration = duration;
	}

	public String getMovie() {
		return movie;
	}

	public void setMovie(String movie) {
		this.movie = movie;
	}

	@Override
	public int hashCode() {
		return Objects.hash(duration, movie, seats, showId, time);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Show other = (Show) obj;
		return duration == other.duration && Objects.equals(movie, other.movie) && Objects.equals(seats, other.seats)
				&& showId == other.showId && Objects.equals(time, other.time);
	}
	
	
}
