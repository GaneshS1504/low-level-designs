package movieticketbooking;

import java.time.LocalDateTime;
import java.util.Objects;

public class SeatLock {

	private Seat seat;
	private Show showId;
	private long timeoutInSeconds;
	private User lockedBy;
	private LocalDateTime lockTime;

	public SeatLock(Seat seat, Show showId, long timeoutInSeconds, User lockedBy, LocalDateTime lockTime) {
		super();
		this.seat = seat;
		this.showId = showId;
		this.timeoutInSeconds = timeoutInSeconds;
		this.lockedBy = lockedBy;
		this.lockTime = lockTime;
	}

	public boolean isLockExpired() {

		if (lockTime == null)
			return true;
		LocalDateTime expiry = lockTime.plusSeconds(timeoutInSeconds);
		return LocalDateTime.now().isAfter(expiry);

	}

	public Seat getSeat() {
		return seat;
	}

	public void setSeat(Seat seat) {
		this.seat = seat;
	}

	public Show getShowId() {
		return showId;
	}

	public void setShowId(Show showId) {
		this.showId = showId;
	}

	public long getTimeoutInSeconds() {
		return timeoutInSeconds;
	}

	public void setTimeoutInSeconds(long timeoutInSeconds) {
		this.timeoutInSeconds = timeoutInSeconds;
	}

	public User getLockedBy() {
		return lockedBy;
	}

	public void setLockedBy(User lockedBy) {
		this.lockedBy = lockedBy;
	}

	public LocalDateTime getLockTime() {
		return lockTime;
	}

	public void setLockTime(LocalDateTime lockTime) {
		this.lockTime = lockTime;
	}

	@Override
	public int hashCode() {
		return Objects.hash(lockTime, lockedBy, seat, showId, timeoutInSeconds);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		SeatLock other = (SeatLock) obj;
		return Objects.equals(lockTime, other.lockTime) && Objects.equals(lockedBy, other.lockedBy)
				&& Objects.equals(seat, other.seat) && Objects.equals(showId, other.showId)
				&& timeoutInSeconds == other.timeoutInSeconds;
	}

}
