package movieticketbooking;

import java.util.List;

public interface ISeatLockProvider {
	
	void lockSeat(Show show, List<Seat> seats, User user) throws Exception;
	void unlockSeats(Show show, List<Seat> seats, User user);
	boolean validateLock(Show show, Seat seat, User user);
    List<Seat> getLockedSeats(Show show);
}
