package Be.manager;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import Be.enity.Customer;
import Be.repository.BookingRepository;
import Be.repository.CustomerRepository;
import Be.repository.RoomRepository;
import Interfaces.IBooking;
import Interfaces.IDate;
import Interfaces.ISchedule;

public class BookingManager implements IBooking, IDate, ISchedule {
	public BookingRepository bookingRepository;
	public Scanner sc;
	public SearchBookingRoom searchBookingRoom;
	public RoomRepository roomRepository;
	public CustomerRepository customerRepository;
	private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

	public BookingManager() {
		bookingRepository = new BookingRepository();
		sc = new Scanner(System.in);
		searchBookingRoom = new SearchBookingRoom();
		roomRepository = new RoomRepository();
		customerRepository = new CustomerRepository();
	}

	public void bookingRoom() {
		LocalDate checkInDate = null;
		LocalDate checkOutDate = null;
		while (true) {
			try {
				System.out.print("Nhập ngày checkin (dd-MM-yyyy): ");
				String checkIn = formatDay(sc.nextLine());
				checkInDate = LocalDate.parse(checkIn, formatter);

				System.out.print("Nhập ngày checkout (dd-MM-yyyy): ");
				String checkOut = formatDay(sc.nextLine());
				checkOutDate = LocalDate.parse(checkOut, formatter);

				if (!checkInDate.isBefore(checkOutDate)) {
					System.out.println("Lỗi ngày");
					continue;
				}
				break;
			} catch (Exception e) {
				System.out.println("Vui lòng nhập lại!");
			}
		}

		String id = String.format("BOOK%03d", bookingRepository.getRoomBooking().size() + 1);
		String cusId = checkNameExist();
		String roomId = checkAvailableRooms(checkInDate, checkOutDate);

		writeFileBooking(id, cusId, roomId, checkInDate, checkOutDate);
	}

	public String checkNameExist() {
		List<Customer> customers = customerRepository.getCustomers();
		Map<String, Customer> customerMap = new HashMap<>();
		List<String> customerNames = new ArrayList<>();

		for (Customer customer : customers) {
			customerMap.put(customer.getName(), customer);
			customerNames.add(customer.getName());
		}

		System.out.print("Nhập tên khách hàng: ");
		String name = sc.nextLine().trim();
		String cusId = "";

		if (!customerMap.containsKey(name)) {
			System.out.println("Chưa có khách hàng");
			cusId = String.format("CUST%03d", customerRepository.getCustomers().size() + 1);
		} else {
			System.out.println("Đã có khách hàng.");
			cusId = customerMap.get(name).getId();
		}

		return cusId;
	}

	public String checkAvailableRooms(LocalDate checkInDate, LocalDate checkOutDate) {
		System.out.println("Danh sách phòng trống:");
		searchBookingRoom.displaySearchBookingRooms(checkInDate, checkOutDate);
		System.out.print("Nhập mã phòng: ");
		return sc.nextLine();
	}

	public void writeFileBooking(String id, String cusId, String roomId, LocalDate checkInDate,
			LocalDate checkOutDate) {
		File f = new File(fileAddressBooking);

		try (BufferedWriter bw = new BufferedWriter(new FileWriter(f, true))) {
			if (f.exists() && f.length() > 0) {
				bw.newLine();
			}

			String line = id + ";" + cusId + ";" + roomId + ";" + checkInDate.format(formatter) + ";"
					+ checkOutDate.format(formatter);

			bw.write(line);
			System.out.println("Đã ghi thông tin đặt phòng.");
			writeFileRoomSchedule(id, cusId, roomId, checkInDate, checkOutDate);

		} catch (Exception e) {
			System.out.println("Lỗi khi ghi file booking:");
			e.printStackTrace();
		}
	}

	public void writeFileRoomSchedule(String id, String cusId, String roomId, LocalDate checkInDate,
			LocalDate checkOutDate) {
		File file = new File(fileAddressRoomSchedule);

		try (BufferedWriter bw1 = new BufferedWriter(new FileWriter(file, true))) {
			long amountDate = ChronoUnit.DAYS.between(checkInDate, checkOutDate);
			bw1.write(roomId + ";" + checkInDate.format(formatter) + ";checkin\n");
			for (int i = 1; i < amountDate - 1; i++) {
				LocalDate stayDate = checkInDate.plusDays(i);
				bw1.write(roomId + ";" + stayDate.format(formatter) + ";staying\n");
			}
			bw1.write(roomId + ";" + checkOutDate.format(formatter) + ";checkout");

			System.out.println("Update History.");

		} catch (Exception e) {
			System.out.println("Lỗi! ");
			e.printStackTrace();
		}
	}
}
