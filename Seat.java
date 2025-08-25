package movieticketbooking;

import java.util.Objects;

public class Seat {
	
	private int seatId;
	private int row;
	
	public Seat(int seatId, int row) {
		super();
		this.seatId = seatId;
		this.row = row;
	}

	public int getSeatId() {
		return seatId;
	}

	public void setSeatId(int seatId) {
		this.seatId = seatId;
	}

	public int getRow() {
		return row;
	}

	public void setRow(int row) {
		this.row = row;
	}

	@Override
	public int hashCode() {
		return Objects.hash(row, seatId);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Seat other = (Seat) obj;
		return row == other.row && seatId == other.seatId;
	}
	
	
}
