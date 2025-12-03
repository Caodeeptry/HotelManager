package Be.manager;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import Be.enity.Room;
import Be.enity.RoomSchedule;
import Be.repository.RoomRepository;
import Be.repository.RoomScheduleRepository;
import Interfaces.IDate;

public class SearchBookingRoom implements IDate {
public RoomRepository roomRepository;
public RoomScheduleRepository roomScheduleRepository;
public SearchBookingRoom() {
	roomRepository= new RoomRepository();
	roomScheduleRepository= new RoomScheduleRepository();
}
public Map<String, List<RoomSchedule>> getBookingRoomList(){
    Map<String, List<RoomSchedule>> results = new HashMap<>();
    List<RoomSchedule> roomSchedules = roomScheduleRepository.getRoomSchedule();
    Set<String> roomNames = new HashSet<>();
    for (RoomSchedule roomSchedule : roomSchedules) {
        roomNames.add(roomSchedule.getRoom().getId());
    }
    for (String roomName : roomNames) {
        List<RoomSchedule> roomScheduleList= new ArrayList<>();
        for (RoomSchedule roomSchedule : roomSchedules) {
            if (roomName.equals(roomSchedule.getRoom().getId())) {
                roomScheduleList.add(roomSchedule);
            }
        }
        results.put(roomName, roomScheduleList);
    }

    return results;
}
public List<String> searchBookingRoom(LocalDate startDate, LocalDate endDate) {
    Map<String, List<RoomSchedule>> results = getBookingRoomList();
    List<String> result = new ArrayList<>();
    for (Map.Entry<String, List<RoomSchedule>> entry : results.entrySet()) {
        List<RoomSchedule> roomSchedules = entry.getValue();
        boolean check = true;
        for (RoomSchedule roomSchedule : roomSchedules) {
            if(roomSchedule.geteRoomSchedule().toString().equalsIgnoreCase("checkin")){
                if (!(endDate.isBefore(roomSchedule.getHistoryTime())||endDate.equals(roomSchedule.getHistoryTime()))) {
                    check = false;
                }
            } else if (roomSchedule.geteRoomSchedule().toString().equalsIgnoreCase("checkout")) {
                if (!(startDate.isBefore(roomSchedule.getHistoryTime())||startDate.equals(roomSchedule.getHistoryTime()))) {
                    check = false;
                }
            }
        }
        if (!check) {
            result.add(entry.getKey());
        }
    }
    return result;

}
public void displaySearchBookingRooms(LocalDate startDate, LocalDate endDate) {
    List<Room> rooms = roomRepository.getRooms();
    List<String> roomNames = searchBookingRoom(startDate, endDate);
    for(Room room : rooms) {
        if(roomNames.contains(room.getId())) {
            continue;
        }
        System.out.println(room.toString());
    }
}

}
