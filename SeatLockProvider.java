package movieticketbooking;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

public class SeatLockProvider implements ISeatLockProvider {

	private final long lockTimeOut;
	private final Map<Show, Map<Seat, SeatLock>> locks;
	private ScheduledExecutorService sweeper = Executors.newScheduledThreadPool(1);

	public SeatLockProvider(long lockTimeOut) {
		this.lockTimeOut = lockTimeOut;
		this.locks = new ConcurrentHashMap<Show, Map<Seat, SeatLock>>();
		sweeper.scheduleAtFixedRate(this::sweep, 60, 90, TimeUnit.SECONDS);
	}

	@Override
	public void lockSeat(Show show, List<Seat> seats, User user) throws Exception {

		Map<Seat, SeatLock> seatLockMapper = locks.computeIfAbsent(show, s -> new ConcurrentHashMap<Seat, SeatLock>());

		synchronized (seatLockMapper) {

			for (Seat seat : seats) {
				if (seatLockMapper.containsKey(seat)) {
					SeatLock exisitngLock = seatLockMapper.get(seat);
					if (!exisitngLock.isLockExpired()) {
						throw new RuntimeException("Seat " + seat.getSeatId() + " is already locked.");
					}
				}
			}

			LocalDateTime now = LocalDateTime.now();
			for (Seat seat : seats) {
				SeatLock lock = new SeatLock(seat, show, lockTimeOut, user, now);
				seatLockMapper.put(seat, lock);
			}
		}
	}

	@Override
	public void unlockSeats(Show show, List<Seat> seats, User user) {

		Map<Seat, SeatLock> seatLocks = locks.get(show);

		if (seatLocks == null)
			return;

		synchronized (seatLocks) {

			for (Seat seat : seats) {
				SeatLock lock = seatLocks.get(seat);
				if (lock != null && lock.getLockedBy().equals(user))
					seatLocks.remove(seat);
			}
		}

	}

	@Override
	public boolean validateLock(Show show, Seat seat, User user) {

		Map<Seat, SeatLock> seatLocks = locks.get(show);
		if (seatLocks == null)
			return false;

		synchronized (seatLocks) {

			SeatLock lock = seatLocks.get(seat);
			return lock != null && !lock.isLockExpired() && lock.getLockedBy().equals(user);
		}
	}

	@Override
	public List<Seat> getLockedSeats(Show show) {

		Map<Seat, SeatLock> seatLocks = locks.get(show);
		if (seatLocks == null) {
			return Collections.emptyList();
		}

		synchronized (seatLocks) {
			return seatLocks.entrySet().stream().filter(entry -> !entry.getValue().isLockExpired())
					.map(Map.Entry::getKey).collect(Collectors.toList());
		}
	}

	private void sweep() {
		LocalDateTime now = LocalDateTime.now();
		for (Map.Entry<Show, Map<Seat, SeatLock>> showEntry : locks.entrySet()) {

			Map<Seat, SeatLock> seatLocks = showEntry.getValue();
			seatLocks.entrySet().removeIf(entry -> entry.getValue().getLockTime()
					.plusSeconds(entry.getValue().getTimeoutInSeconds()).isBefore(now));
		}

	}
}
