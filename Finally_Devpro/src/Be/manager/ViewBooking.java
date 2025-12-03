package Be.manager;
import java.util.ArrayList;
import java.util.List;
import Be.enity.RoomBooking;
import Be.repository.BookingRepository;
import Interfaces.IBooking;
import Interfaces.IDate;

public class ViewBooking  implements IBooking {
public BookingRepository bookingrepository;
public ViewBooking() {
	bookingrepository= new BookingRepository();
}
public void displayBooking() {
	List<RoomBooking> bookings= bookingrepository.getRoomBooking();
	for(RoomBooking booking:bookings) {
		System.out.println(booking.toString());
	}
}

}
