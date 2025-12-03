package Be.repository;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import Be.enity.Customer;
import Be.enity.Room;
import Be.enity.RoomBooking;
import Interfaces.IBooking;

public class BookingRepository implements IBooking {
	private List<RoomBooking> bookings;

	public BookingRepository() {
		bookings = mockDataInFile();
	}
	public List<RoomBooking> getRoomBooking(){
		return bookings;
	}

	private List<RoomBooking> mockDataInFile() {
		List<RoomBooking> list = new ArrayList<RoomBooking>();
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
		File f = null;
		BufferedReader br = null;
		try {
			f = new File(fileAddressBooking);
			br = new BufferedReader(new FileReader(f));
			String line;
			br.readLine();
			while ((line = br.readLine()) != null) {
				String[] parts = line.split(";");
				String id = parts[0];
				Customer customer = new Customer(parts[1]);
				Room room = new Room(parts[2]);
				DateTimeFormatter fommater;
				LocalDate din = LocalDate.parse(parts[3], formatter);
				LocalDate dout = LocalDate.parse(parts[4], formatter);
				list.add(new RoomBooking(id, customer, room, din, dout));
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return list;
	}

}
