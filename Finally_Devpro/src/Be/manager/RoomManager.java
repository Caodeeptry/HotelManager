package Be.manager;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import Be.enity.Room;
import Be.enity.RoomSchedule;
import Be.repository.RoomRepository;
import Be.repository.RoomScheduleRepository;
import Interfaces.IDate;
import Interfaces.IRoom;

public class RoomManager implements IRoom, IDate {
	public Scanner sc;
	public RoomRepository roomRepository;
	public RoomScheduleRepository roomScheduleRepository;

	public RoomManager() {
		sc = new Scanner(System.in);
		roomRepository = new RoomRepository();
		roomScheduleRepository = new RoomScheduleRepository();
	}

	public void menu() {

		do {
			System.out.println("=====MENU======");
			System.out.println("1.Hiển thị danh sách phòng");
			System.out.println("2.Tra cứu phòng theo loại(SINGLE,DOUBLE,SUITE)");
			System.out.println("0.Thoát");
			System.out.println("Mời nhập lựa chọn của bạn:");
			int choice = Integer.parseInt(sc.nextLine());
			switch (choice) {
			case 1:
				displayRoom();
				break;
			case 2:
				System.out.print("Nhập loại phòng(SINGLE,DOUBLE,SUITE)");
				String type = sc.nextLine().toUpperCase();
				findRoomByType(type);
				break;
			case 3:
				break;

			default:
				System.out.println("Không hợp lệ");
				break;
			}
		} while (true);
	}

	private void displayRoom() {
		List<Room> rooms = roomRepository.getRooms();
		for (Room room : rooms) {
			System.out.println(room.toString());
		}
	}

	public Map<String, RoomSchedule> getCheckOutList() {
		Map<String, RoomSchedule> result = new HashMap<>();
		List<RoomSchedule> roomSchedules = roomScheduleRepository.getRoomSchedule();
		for (RoomSchedule roomSchedule : roomSchedules) {
			if (roomSchedule.geteRoomSchedule().toString().equalsIgnoreCase("checkout")) {
				result.put(roomSchedule.getRoom().getId(), roomSchedule);
			}
		}
		return result;
	}

	public Map<String, RoomSchedule> getCheckInList() {
		Map<String, RoomSchedule> result = new HashMap<>();
		RoomScheduleRepository roomScheduleRepository = new RoomScheduleRepository();
		List<RoomSchedule> roomSchedules = roomScheduleRepository.getRoomSchedule();
		for (RoomSchedule roomSchedule : roomSchedules) {
			if (roomSchedule.geteRoomSchedule().toString().equalsIgnoreCase("checkin")) {
				result.put(roomSchedule.getRoom().getId(), roomSchedule);
			}
		}
		return result;
	}

	private void findRoomByType(String type) {
		Map<String, RoomSchedule> resultCheckOut = getCheckOutList();
		Map<String, RoomSchedule> resultCheckIn = getCheckInList();
		List<RoomSchedule> roomSchedules = roomScheduleRepository.getRoomSchedule();
		List<Room> rooms = roomRepository.getRooms();

		for (Room room : rooms) {
			String id = room.getId();
			if (resultCheckIn.containsKey(id) && resultCheckOut.containsKey(id)) {
				LocalDate dayCheckIn = resultCheckIn.get(id).getHistoryTime();
				LocalDate dayCheckOut = resultCheckOut.get(id).getHistoryTime();
				if (today.isBefore(dayCheckIn) || today.isAfter(dayCheckOut)) {
					if (resultCheckOut.get(id).geteRoomSchedule().toString().equalsIgnoreCase(type)) {
						System.out.println(room.toString());
					}
				}
			} else {
				if (room.getType().toString().equalsIgnoreCase(type)) {
					System.out.println(room.toString());
				}
			}
		}
	}

}
