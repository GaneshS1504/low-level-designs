package movieticketbooking;

import java.util.HashMap;
import java.util.Map;

public class BookingRepository {

	Map<String, Booking> showMap = new HashMap<String, Booking>();

	public void save(Booking bookingRrquest) {

		String id = bookingRrquest.getId();
		showMap.put(id, bookingRrquest);
	}
}
