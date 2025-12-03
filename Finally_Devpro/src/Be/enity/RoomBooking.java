package Be.enity;

import java.time.LocalDate;

public class RoomBooking {
private String id;
private Customer customers;
private Room room;
private LocalDate din;
private LocalDate dout;
public RoomBooking(String id, Customer customers, Room room, LocalDate din, LocalDate dout) {
	super();
	this.id = id;
	this.customers = customers;
	this.room = room;
	this.din = din;
	this.dout = dout;
}
public String getId() {
	return id;
}
public void setId(String id) {
	this.id = id;
}
public Customer getCustomers() {
	return customers;
}
public void setCustomers(Customer customers) {
	this.customers = customers;
}
public Room getRoom() {
	return room;
}
public void setRoom(Room room) {
	this.room = room;
}
public LocalDate getDin() {
	return din;
}
public void setDin(LocalDate din) {
	this.din = din;
}
public LocalDate getDout() {
	return dout;
}
public void setDout(LocalDate dout) {
	this.dout = dout;
}
public void FindBookingRecord( ) {
	
}
@Override
public String toString() {
	return "RoomBooking [id=" + id + ", customers=" + customers + ", room=" + room + ", din=" + din + ", dout=" + dout
			+ "]";
}

}
